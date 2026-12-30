package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibleForward
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R
import com.example.ui.theme.BadgeAnimal
import com.example.ui.theme.BadgeDivyang
import com.example.ui.theme.BadgeHomelessWarm
import com.example.ui.theme.BadgeMedical
import com.example.ui.theme.BadgeNature

object BrandInfo {
    const val NAME = "Bhikhari Ji"
    const val TAGLINE_HI = "मानवता की सेवा – सबका साथ"
    const val TAGLINE_EN = "Service to Humanity – Together for All"
    const val HERO_HEADLINE_HI = "मानवता की सेवा – जीवों और प्रकृति की रक्षा"
    const val HERO_HEADLINE_EN = "Serving Humanity, Protecting Life & Nature"
    const val HERO_DESC_HI = "दिव्यांग, बीमार, बेघर, पशु-पक्षियों और पर्यावरण के लिए समर्पित सामाजिक संस्था।"
    const val HERO_DESC_EN = "A social initiative dedicated to persons with disabilities, the sick, homeless, animals, and nature."
    const val MOTTO_PILL_HI = "आइए मिलकर बनाएं एक बेहतर और दयालु समाज..."
    const val MOTTO_PILL_EN = "Let's build a kinder, brighter society together..."
    const val MISSION_HI = "दिव्यांग, बीमार, बेघर, पशु-पक्षियों और प्रकृति की सेवा करना ही हमारा उद्देश्य है।"
    const val MISSION_EN = "Our mission is to serve the disabled, sick, homeless, animals, and nature with compassion."
    const val PHONE = "+91-98765-43210"
    const val PHONE_RAW = "+919876543210"
    const val EMAIL = "info@bhikhariji.org"
    const val LOCATION = "Patna, Bihar, India"
    const val ADDRESS_FULL_HI = "गांधी मैदान के पास, पटना, बिहार 800001, भारत"
    const val ADDRESS_FULL_EN = "Near Gandhi Maidan, Patna, Bihar 800001, India"
    const val UPI_ID = "bhikhariji@upi"
}

enum class ServiceId(val key: String) {
    DIVYANG("divyang"),
    MEDICAL("medical"),
    HOMELESS("homeless"),
    ANIMAL("animal"),
    NATURE("nature"),
}

data class ServiceItem(
    val id: ServiceId,
    val titleHi: String,
    val titleEn: String,
    val shortDescHi: String,
    val shortDescEn: String,
    val fullDescHi: String,
    val fullDescEn: String,
    val highlightsHi: List<String>,
    val highlightsEn: List<String>,
    val impactValue: String,
    val impactLabelHi: String,
    val impactLabelEn: String,
    val badgeColor: Color,
    val icon: ImageVector,
    @DrawableRes val imageRes: Int,
)

data class ImpactMetric(
    val value: String,
    val labelHi: String,
    val labelEn: String,
    val icon: ImageVector,
    val accentColor: Color,
)

data class GalleryPhoto(
    val id: String,
    val titleHi: String,
    val titleEn: String,
    val categoryKey: String,
    val categoryLabelHi: String,
    val categoryLabelEn: String,
    val captionHi: String,
    val captionEn: String,
    val location: String,
    @DrawableRes val imageRes: Int,
)

data class DonationCause(
    val key: String,
    val labelHi: String,
    val labelEn: String,
    val suggestedImpactHi: String,
    val suggestedImpactEn: String,
)

data class DonationRecord(
    val id: String,
    val amount: Int,
    val causeLabel: String,
    val donorName: String,
    val paymentMethod: String,
    val dateText: String,
)

data class VolunteerRecord(
    val passId: String,
    val name: String,
    val phone: String,
    val city: String,
    val area: String,
    val dateText: String,
)

data class ContactMessage(
    val id: String,
    val name: String,
    val phone: String,
    val message: String,
    val dateText: String,
)

object BhikhariJiRepository {
    val services = listOf(
        ServiceItem(
            id = ServiceId.DIVYANG,
            titleHi = "दिव्यांग सहायता",
            titleEn = "Divyang Support",
            shortDescHi = "दिव्यांग व्यक्तियों के लिए सहायता, उपकरण और सम्मान।",
            shortDescEn = "Mobility aids, care, and dignity for differently-abled individuals.",
            fullDescHi = "भिकारी जी संस्था जरूरतमंद दिव्यांग भाई-बहनों को निःशुल्क व्हीलचेयर, वैशाखी, श्रवण यंत्र और सहायक उपकरण उपलब्ध कराती है। साथ ही उनके सम्मानजनक जीवन और स्वावलंबन के लिए निरंतर सहयोग देती है।",
            fullDescEn = "Bhikhari Ji provides free wheelchairs, crutches, hearing aids, and assistive devices to persons with disabilities, helping them live independently with full dignity and community support.",
            highlightsHi = listOf(
                "निःशुल्क व्हीलचेयर और ट्राईसाइकिल वितरण",
                "कृत्रिम अंग व वैशाखी सहयोग शिविर",
                "शिक्षा व स्वरोजगार मार्गदर्शन सहायता",
                "सम्मानपूर्वक देखभाल एवं परिवार परामर्श",
            ),
            highlightsEn = listOf(
                "Free wheelchair & tricycle distribution",
                "Assistive aid & mobility support camps",
                "Education & self-reliance guidance",
                "Dignified home care & family counseling",
            ),
            impactValue = "5,000+",
            impactLabelHi = "दिव्यांग जनों का सहयोग",
            impactLabelEn = "Divyang Lives Supported",
            badgeColor = BadgeDivyang,
            icon = Icons.Rounded.AccessibleForward,
            imageRes = R.drawable.img_service_divyang,
        ),
        ServiceItem(
            id = ServiceId.MEDICAL,
            titleHi = "बीमारों की सेवा",
            titleEn = "Medical Help",
            shortDescHi = "जरूरतमंद मरीजों के लिए सहयोग और सेवा।",
            shortDescEn = "Compassionate hospital care, medicines, and relief for needy patients.",
            fullDescHi = "अस्पतालों में असहाय और आर्थिक रूप से कमजोर मरीजों को दवाइयां, देखभाल, रक्त सहायता और आवश्यक उपचार उपलब्ध कराना हमारी प्राथमिकता है। हमारी टीम रोजाना सरकारी अस्पतालों में मरीजों की सेवा में उपस्थित रहती है।",
            fullDescEn = "Our volunteers visit government hospitals daily to support underprivileged patients with essential medicines, bedside care, blood donation coordination, and emergency treatment support.",
            highlightsHi = listOf(
                "निःशुल्क दवा वितरण एवं स्वास्थ्य जांच शिविर",
                "असहाय मरीजों की अस्पताल में देखभाल",
                "आपातकालीन रक्तदान एवं एंबुलेंस सहायता",
                "गंभीर बीमारियों में आर्थिक उपचार सहयोग",
            ),
            highlightsEn = listOf(
                "Free medicine drives & health checkup camps",
                "Bedside care for unattended hospital patients",
                "Emergency blood & ambulance coordination",
                "Financial relief for critical treatments",
            ),
            impactValue = "10,000+",
            impactLabelHi = "रोगियों की मदद",
            impactLabelEn = "Patients Assisted",
            badgeColor = BadgeMedical,
            icon = Icons.Rounded.MedicalServices,
            imageRes = R.drawable.img_service_medical,
        ),
        ServiceItem(
            id = ServiceId.HOMELESS,
            titleHi = "बेघर और गरीब",
            titleEn = "Homeless Support",
            shortDescHi = "भोजन, वस्त्र और आश्रय की व्यवस्था।",
            shortDescEn = "Warm meals, clothing drives, blankets, and shelter support.",
            fullDescHi = "सड़क किनारे रहने वाले बेघर, वृद्ध और जरूरतमंद परिवारों को गर्म पौष्टिक भोजन, साफ वस्त्र, सर्दियों में कंबल और सुरक्षित आश्रय मुहैया कराने के लिए हमारे सामुदायिक रसोई अभियान नियमित चलते हैं।",
            fullDescEn = "Through regular community kitchens and outreach drives, we deliver freshly cooked nutritious meals, clean clothing, winter blankets, and shelter referrals to homeless and elderly citizens.",
            highlightsHi = listOf(
                "प्रतिदिन पौष्टिक गर्म भोजन वितरण सेवा",
                "वस्त्र, कंबल व स्वच्छता किट अभियान",
                "बुजुर्गों और बेसहारा लोगों के लिए आश्रय सहयोग",
                "त्योहारों पर विशेष अन्नदान व उपहार सेवा",
            ),
            highlightsEn = listOf(
                "Daily hot & nutritious meal distribution",
                "Clothing, winter blanket & hygiene kit drives",
                "Shelter linkage for elderly & homeless citizens",
                "Festive grain & care package outreach",
            ),
            impactValue = "50,000+",
            impactLabelHi = "लोगों की सहायता",
            impactLabelEn = "People Reached",
            badgeColor = BadgeHomelessWarm,
            icon = Icons.Rounded.Restaurant,
            imageRes = R.drawable.img_service_homeless,
        ),
        ServiceItem(
            id = ServiceId.ANIMAL,
            titleHi = "जीव-जंतु सेवा",
            titleEn = "Animal Care",
            shortDescHi = "बेजुबान जानवरों की सुरक्षा, उपचार और भोजन।",
            shortDescEn = "Rescue, feeding, first-aid, and protection for stray animals.",
            fullDescHi = "बेजुबान गौमाता, श्वान और पक्षियों को प्रतिदिन भोजन, स्वच्छ जल और घायल पशुओं का प्राथमिक उपचार देना मानवता का सच्चा धर्म है। हमारी टीम पूरे पटना में नियमित चारा और जल पात्र अभियान चलाती है।",
            fullDescEn = "Caring for voiceless street animals and birds through daily feeding, clean water bowls, and emergency first aid is central to our ethos. Volunteers run regular fodder and rescue rounds across Patna.",
            highlightsHi = listOf(
                "बेसहारा गायों और श्वानों को प्रतिदिन भोजन",
                "घायल पशु-पक्षियों का प्राथमिक उपचार व बचाव",
                "गर्मी में स्वच्छ पेयजल सकोरे वितरण अभियान",
                "पशु सुरक्षा एवं करुणा जागरूकता कार्यक्रम",
            ),
            highlightsEn = listOf(
                "Daily feeding for stray cows and dogs",
                "First-aid rescue for injured animals & birds",
                "Summer water bowl placement drives",
                "Community compassion & animal safety awareness",
            ),
            impactValue = "12,000+",
            impactLabelHi = "पशु-पक्षियों की सेवा",
            impactLabelEn = "Animals Fed & Treated",
            badgeColor = BadgeAnimal,
            icon = Icons.Rounded.Pets,
            imageRes = R.drawable.img_service_animal,
        ),
        ServiceItem(
            id = ServiceId.NATURE,
            titleHi = "प्रकृति संरक्षण",
            titleEn = "Nature Care",
            shortDescHi = "पेड़-पौधे, पर्यावरण और हरियाली के लिए अभियान।",
            shortDescEn = "Tree plantation, clean surroundings, and green Earth campaigns.",
            fullDescHi = "'हरियाली ही जीवन है' के संकल्प के साथ हम स्कूलों, पार्कों, सड़कों के किनारे और ग्रामीण क्षेत्रों में बड़े पैमाने पर वृक्षारोपण करते हैं और उनकी नियमित देखभाल सुनिश्चित करते हैं।",
            fullDescEn = "Guided by 'Greenery is Life', our volunteers plant and nurture native saplings across schools, parks, roadsides, and rural belts while leading cleanliness and plastic-free drives.",
            highlightsHi = listOf(
                "1,00,000+ से अधिक पौधों का रोपण व संरक्षण",
                "साप्ताहिक स्वच्छता व प्लास्टिक मुक्त अभियान",
                "स्कूलों व गांवों में पर्यावरण जागरूकता रैली",
                "पौधों के संरक्षण व सिंचाई हेतु ट्री-गार्ड सेवा",
            ),
            highlightsEn = listOf(
                "1,00,000+ native saplings planted & nurtured",
                "Weekly cleanliness & plastic-free drives",
                "Eco-awareness workshops in schools & villages",
                "Tree-guard & regular watering stewardship",
            ),
            impactValue = "1,00,000+",
            impactLabelHi = "पेड़ लगाए गए",
            impactLabelEn = "Trees Planted",
            badgeColor = BadgeNature,
            icon = Icons.Rounded.Eco,
            imageRes = R.drawable.img_service_nature,
        ),
    )

    val impactMetrics = listOf(
        ImpactMetric(
            value = "50,000+",
            labelHi = "लोगों की सहायता",
            labelEn = "People Helped",
            icon = Icons.Rounded.Groups,
            accentColor = BadgeDivyang,
        ),
        ImpactMetric(
            value = "5,000+",
            labelHi = "दिव्यांग जनों का सहयोग",
            labelEn = "Divyang Supported",
            icon = Icons.Rounded.AccessibleForward,
            accentColor = BadgeHomelessWarm,
        ),
        ImpactMetric(
            value = "10,000+",
            labelHi = "रोगियों की मदद",
            labelEn = "Patients Aided",
            icon = Icons.Rounded.LocalHospital,
            accentColor = BadgeMedical,
        ),
        ImpactMetric(
            value = "1,00,000+",
            labelHi = "पेड़ लगाए गए",
            labelEn = "Trees Planted",
            icon = Icons.Rounded.Park,
            accentColor = BadgeNature,
        ),
    )

    val galleryPhotos = listOf(
        GalleryPhoto(
            id = "g1",
            titleHi = "वस्त्र वितरण अभियान",
            titleEn = "Clothing Distribution",
            categoryKey = "homeless",
            categoryLabelHi = "भोजन व वस्त्र",
            categoryLabelEn = "Food & Aid",
            captionHi = "जरूरतमंद परिवारों को साफ वस्त्र और आवश्यक सामग्री भेंट करते हमारे स्वयंसेवक।",
            captionEn = "Volunteers handing clean clothing and essentials to families in Patna.",
            location = "Patna, Bihar",
            imageRes = R.drawable.img_gallery_clothes,
        ),
        GalleryPhoto(
            id = "g2",
            titleHi = "सामुदायिक भोजन सेवा",
            titleEn = "Community Meal Drive",
            categoryKey = "homeless",
            categoryLabelHi = "भोजन व वस्त्र",
            categoryLabelEn = "Food & Aid",
            captionHi = "बेघर और बुजुर्ग नागरिकों के लिए गर्म व पौष्टिक भोजन वितरण।",
            captionEn = "Serving warm freshly cooked meals with love and dignity.",
            location = "Gandhi Maidan, Patna",
            imageRes = R.drawable.img_service_homeless,
        ),
        GalleryPhoto(
            id = "g3",
            titleHi = "अस्पताल में रोगी सेवा",
            titleEn = "Hospital Patient Care",
            categoryKey = "medical",
            categoryLabelHi = "चिकित्सा",
            categoryLabelEn = "Medical",
            captionHi = "बुजुर्ग और असहाय मरीजों की स्वास्थ्य देखभाल व दवा सहयोग।",
            captionEn = "Compassionate bedside care and medicine support at a community ward.",
            location = "PMCH Area, Patna",
            imageRes = R.drawable.img_service_medical,
        ),
        GalleryPhoto(
            id = "g4",
            titleHi = "गौ एवं जीव-जंतु सेवा",
            titleEn = "Cow & Animal Feeding",
            categoryKey = "animal",
            categoryLabelHi = "पशु सेवा",
            categoryLabelEn = "Animal Care",
            captionHi = "बेसहारा गौमाता और पशुओं को प्रतिदिन चारा और भोजन अर्पण।",
            captionEn = "Daily fodder and caring nourishment for stray cattle.",
            location = "Kankarbagh, Patna",
            imageRes = R.drawable.img_gallery_cow,
        ),
        GalleryPhoto(
            id = "g5",
            titleHi = "हरियाली ही जीवन है",
            titleEn = "Tree Plantation Drive",
            categoryKey = "nature",
            categoryLabelHi = "प्रकृति",
            categoryLabelEn = "Nature",
            captionHi = "हरित भारत अभियान के तहत नए पौधों का रोपण और संरक्षण।",
            captionEn = "Planting native saplings to build a greener, healthier tomorrow.",
            location = "Danapur Belt, Bihar",
            imageRes = R.drawable.img_service_nature,
        ),
        GalleryPhoto(
            id = "g6",
            titleHi = "दिव्यांग जन सहयोग",
            titleEn = "Divyang Mobility Care",
            categoryKey = "divyang",
            categoryLabelHi = "दिव्यांग",
            categoryLabelEn = "Divyang",
            captionHi = "व्हीलचेयर पर एक मुस्कुराते बालक के साथ स्नेह और संबल के पल।",
            captionEn = "Sharing smiles, mobility aids, and companionship with a young boy.",
            location = "Eco Park, Patna",
            imageRes = R.drawable.img_hero_banner,
        ),
        GalleryPhoto(
            id = "g7",
            titleHi = "श्वान देखभाल व उपचार",
            titleEn = "Stray Dog Care",
            categoryKey = "animal",
            categoryLabelHi = "पशु सेवा",
            categoryLabelEn = "Animal Care",
            captionHi = "सड़क पर रहने वाले बेजुबान श्वानों की सुरक्षा व देखभाल।",
            captionEn = "Tender attention and care for friendly community dogs.",
            location = "Boring Road, Patna",
            imageRes = R.drawable.img_service_animal,
        ),
        GalleryPhoto(
            id = "g8",
            titleHi = "सहायता उपकरण भेंट",
            titleEn = "Assistive Aid Camp",
            categoryKey = "divyang",
            categoryLabelHi = "दिव्यांग",
            categoryLabelEn = "Divyang",
            captionHi = "जरूरतमंद दिव्यांग व्यक्तियों के साथ प्रत्यक्ष भेंट एवं सेवा।",
            captionEn = "Direct outreach and assistance for persons with disabilities.",
            location = "Patna City, Bihar",
            imageRes = R.drawable.img_service_divyang,
        ),
    )

    val donationCauses = listOf(
        DonationCause(
            key = "general",
            labelHi = "मानवता कोष (सभी सेवाएं)",
            labelEn = "Humanity Fund (All)",
            suggestedImpactHi = "आपका सहयोग भोजन, दवा, पशु सेवा और वृक्षारोपण में समान रूप से लगेगा।",
            suggestedImpactEn = "Supports meals, healthcare, animal care, and tree plantation wherever most needed.",
        ),
        DonationCause(
            key = "divyang",
            labelHi = "दिव्यांग सहायता",
            labelEn = "Divyang Support",
            suggestedImpactHi = "व्हीलचेयर, वैशाखी और सहायक उपकरण उपलब्ध कराने में सहयोग।",
            suggestedImpactEn = "Helps provide wheelchairs, crutches, and assistive devices.",
        ),
        DonationCause(
            key = "medical",
            labelHi = "बीमारों की सेवा",
            labelEn = "Medical Help",
            suggestedImpactHi = "जरूरतमंद मरीजों को आवश्यक दवाइयां और उपचार सहयोग।",
            suggestedImpactEn = "Provides medicines and bedside relief for hospital patients.",
        ),
        DonationCause(
            key = "homeless",
            labelHi = "बेघर भोजन व वस्त्र",
            labelEn = "Meals & Clothing",
            suggestedImpactHi = "₹51 प्रति व्यक्ति गर्म पौष्टिक भोजन और स्वच्छ वस्त्र वितरण।",
            suggestedImpactEn = "Sponsors freshly cooked meals and clean clothing kits.",
        ),
        DonationCause(
            key = "animal",
            labelHi = "जीव-जंतु सेवा",
            labelEn = "Animal Care",
            suggestedImpactHi = "बेजुबान पशुओं के लिए भोजन, जल पात्र और प्राथमिक उपचार।",
            suggestedImpactEn = "Provides fodder, water bowls, and first aid for stray animals.",
        ),
        DonationCause(
            key = "nature",
            labelHi = "प्रकृति संरक्षण",
            labelEn = "Plant Trees",
            suggestedImpactHi = "₹101 से 1 पौधा रोपने और उसकी सुरक्षा का संकल्प।",
            suggestedImpactEn = "Sponsors planting and nurturing native green saplings.",
        ),
    )

    val presetAmounts = listOf(101, 251, 501, 1100, 2500, 5100)

    fun impactMessageForAmount(amount: Int, isHindi: Boolean): String = when {
        amount >= 5000 -> if (isHindi) "1 व्हीलचेयर या 100 लोगों का भोजन सहयोग" else "Supports 1 wheelchair or 100 warm meals"
        amount >= 2500 -> if (isHindi) "50 जरूरतमंदों का भोजन व दवा सहायता" else "Sponsors 50 meals & essential medicines"
        amount >= 1100 -> if (isHindi) "20 परिवारों का भोजन या 10 पौधे रोपण" else "Feeds 20 people or plants 10 saplings"
        amount >= 500 -> if (isHindi) "10 लोगों का गर्म भोजन व पशु चारा सेवा" else "Sponsors 10 warm meals & animal fodder"
        amount >= 250 -> if (isHindi) "5 लोगों का भोजन या 2 पौधे संरक्षण" else "Provides 5 meals or nurtures 2 trees"
        else -> if (isHindi) "हर छोटा योगदान किसी के चेहरे पर मुस्कान लाता है" else "Every small gift brings hope and a smile"
    }
}
