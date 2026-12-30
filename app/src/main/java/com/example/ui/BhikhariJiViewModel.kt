package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.data.ContactMessage
import com.example.data.DonationRecord
import com.example.data.VolunteerRecord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class BhikhariJiUiState(
    val isHindi: Boolean = true,
    val selectedGalleryFilter: String = "all",
    val selectedCauseKey: String = "general",
    val selectedDonationAmount: Int = 501,
    val selectedPaymentMethod: String = "PhonePe",
    val donationRecords: List<DonationRecord> = emptyList(),
    val volunteerRecords: List<VolunteerRecord> = emptyList(),
    val contactMessages: List<ContactMessage> = emptyList(),
)

class BhikhariJiViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow(
        BhikhariJiUiState(
            isHindi = prefs.getBoolean(KEY_IS_HINDI, true),
            donationRecords = loadDonations(),
            volunteerRecords = loadVolunteers(),
            contactMessages = loadContacts(),
        )
    )
    val uiState: StateFlow<BhikhariJiUiState> = _uiState.asStateFlow()

    fun toggleLanguage() {
        val next = !_uiState.value.isHindi
        prefs.edit().putBoolean(KEY_IS_HINDI, next).apply()
        _uiState.update { it.copy(isHindi = next) }
    }

    fun setGalleryFilter(key: String) {
        _uiState.update { it.copy(selectedGalleryFilter = key) }
    }

    fun setDonationCause(causeKey: String) {
        _uiState.update { it.copy(selectedCauseKey = causeKey) }
    }

    fun setDonationAmount(amount: Int) {
        _uiState.update { it.copy(selectedDonationAmount = amount.coerceAtLeast(1)) }
    }

    fun setPaymentMethod(method: String) {
        _uiState.update { it.copy(selectedPaymentMethod = method) }
    }

    fun recordDonation(amount: Int, causeLabel: String, donorName: String, paymentMethod: String): DonationRecord {
        val cleanName = donorName.trim().ifEmpty { if (_uiState.value.isHindi) "सहयोगी दाता" else "Kind Supporter" }
        val record = DonationRecord(
            id = "BJ-${System.currentTimeMillis() % 100000}",
            amount = amount,
            causeLabel = causeLabel,
            donorName = cleanName,
            paymentMethod = paymentMethod,
            dateText = formattedNow(),
        )
        val updated = (listOf(record) + _uiState.value.donationRecords).take(25)
        saveDonations(updated)
        _uiState.update { it.copy(donationRecords = updated) }
        return record
    }

    fun registerVolunteer(name: String, phone: String, city: String, area: String): VolunteerRecord {
        val record = VolunteerRecord(
            passId = "VOL-${(1000 + (System.currentTimeMillis() % 8999))}",
            name = name.trim(),
            phone = phone.trim(),
            city = city.trim().ifEmpty { "Patna, Bihar" },
            area = area,
            dateText = formattedNow(),
        )
        val updated = (listOf(record) + _uiState.value.volunteerRecords).take(20)
        saveVolunteers(updated)
        _uiState.update { it.copy(volunteerRecords = updated) }
        return record
    }

    fun submitContactMessage(name: String, phone: String, message: String): ContactMessage {
        val record = ContactMessage(
            id = "MSG-${System.currentTimeMillis() % 10000}",
            name = name.trim(),
            phone = phone.trim(),
            message = message.trim(),
            dateText = formattedNow(),
        )
        val updated = (listOf(record) + _uiState.value.contactMessages).take(20)
        saveContacts(updated)
        _uiState.update { it.copy(contactMessages = updated) }
        return record
    }

    private fun formattedNow(): String =
        SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())

    private fun saveDonations(list: List<DonationRecord>) {
        val arr = JSONArray()
        list.forEach { d ->
            arr.put(
                JSONObject().apply {
                    put("id", d.id)
                    put("amount", d.amount)
                    put("causeLabel", d.causeLabel)
                    put("donorName", d.donorName)
                    put("paymentMethod", d.paymentMethod)
                    put("dateText", d.dateText)
                }
            )
        }
        prefs.edit().putString(KEY_DONATIONS, arr.toString()).apply()
    }

    private fun loadDonations(): List<DonationRecord> {
        val raw = prefs.getString(KEY_DONATIONS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        DonationRecord(
                            id = o.optString("id"),
                            amount = o.optInt("amount"),
                            causeLabel = o.optString("causeLabel"),
                            donorName = o.optString("donorName"),
                            paymentMethod = o.optString("paymentMethod"),
                            dateText = o.optString("dateText"),
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun saveVolunteers(list: List<VolunteerRecord>) {
        val arr = JSONArray()
        list.forEach { v ->
            arr.put(
                JSONObject().apply {
                    put("passId", v.passId)
                    put("name", v.name)
                    put("phone", v.phone)
                    put("city", v.city)
                    put("area", v.area)
                    put("dateText", v.dateText)
                }
            )
        }
        prefs.edit().putString(KEY_VOLUNTEERS, arr.toString()).apply()
    }

    private fun loadVolunteers(): List<VolunteerRecord> {
        val raw = prefs.getString(KEY_VOLUNTEERS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        VolunteerRecord(
                            passId = o.optString("passId"),
                            name = o.optString("name"),
                            phone = o.optString("phone"),
                            city = o.optString("city"),
                            area = o.optString("area"),
                            dateText = o.optString("dateText"),
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun saveContacts(list: List<ContactMessage>) {
        val arr = JSONArray()
        list.forEach { m ->
            arr.put(
                JSONObject().apply {
                    put("id", m.id)
                    put("name", m.name)
                    put("phone", m.phone)
                    put("message", m.message)
                    put("dateText", m.dateText)
                }
            )
        }
        prefs.edit().putString(KEY_CONTACTS, arr.toString()).apply()
    }

    private fun loadContacts(): List<ContactMessage> {
        val raw = prefs.getString(KEY_CONTACTS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        ContactMessage(
                            id = o.optString("id"),
                            name = o.optString("name"),
                            phone = o.optString("phone"),
                            message = o.optString("message"),
                            dateText = o.optString("dateText"),
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    companion object {
        private const val PREFS_NAME = "bhikhari_ji_prefs"
        private const val KEY_IS_HINDI = "is_hindi"
        private const val KEY_DONATIONS = "donations_json"
        private const val KEY_VOLUNTEERS = "volunteers_json"
        private const val KEY_CONTACTS = "contacts_json"
    }
}
