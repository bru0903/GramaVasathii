package com.gramavasathi.data.model

// ─── Farm Stay ────────────────────────────────────────────────────────────────
data class FarmStay(
    val id: String = "",
    val name: String = "",
    val village: String = "",
    val district: String = "",
    val description: String = "",
    val pricePerNight: Int = 0,
    val readinessScore: Int = 0,
    val isVerified: Boolean = false,
    val imageUrl: String = "",
    val activities: List<String> = emptyList(),
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val hostName: String = "",
    val hostPhone: String = ""
)

// ─── Host Checklist ───────────────────────────────────────────────────────────
enum class ChecklistCategory { HYGIENE, COMFORT, SAFETY, FOOD }

data class ChecklistItem(
    val id: String,
    val title: String,
    val description: String,
    val category: ChecklistCategory,
    val points: Int = 10,
    var isChecked: Boolean = false
)

fun defaultChecklist(): List<ChecklistItem> = listOf(
    ChecklistItem("1", "Clean bed linen & pillow covers",
        "Fresh sheets washed before each guest. Sun-dried preferred.", ChecklistCategory.HYGIENE),
    ChecklistItem("2", "Western toilet or clean squat toilet",
        "Scrubbed daily. Provide a western-style adapter if possible.", ChecklistCategory.HYGIENE),
    ChecklistItem("3", "Safe drinking water available",
        "Filtered or boiled water in a clean vessel. Label clearly.", ChecklistCategory.SAFETY),
    ChecklistItem("4", "Mosquito net or repellent provided",
        "Essential for rural stays. Net is preferred by city guests.", ChecklistCategory.COMFORT),
    ChecklistItem("5", "Mobile charging point in room",
        "One working socket near the bed. City guests always need this.", ChecklistCategory.COMFORT),
    ChecklistItem("6", "Basic bathroom amenities",
        "Soap, mug, bucket. Shampoo is a bonus delight.", ChecklistCategory.HYGIENE),
    ChecklistItem("7", "Home-cooked breakfast included",
        "Ragi mudde, akki roti, or idli-sambar. Local food is a highlight!", ChecklistCategory.FOOD),
    ChecklistItem("8", "Alert guests about spice levels",
        "City guests may not handle Malnad spice. Offer a mild option.", ChecklistCategory.FOOD),
    ChecklistItem("9", "Emergency contact list on wall",
        "Local hospital, police, and host phone visible in guest room.", ChecklistCategory.SAFETY),
    ChecklistItem("10", "Farm activity schedule shared",
        "Brief printed sheet of available activities and timings.", ChecklistCategory.COMFORT)
)

// ─── Booking ──────────────────────────────────────────────────────────────────
data class Booking(
    val id: String = "",
    val farmId: String = "",
    val farmName: String = "",
    val guestName: String = "",
    val checkInDate: String = "",
    val checkOutDate: String = "",
    val guestCount: Int = 1,
    val mealPreference: String = "",
    val specialRequests: String = "",
    val totalPrice: Int = 0,
    val status: BookingStatus = BookingStatus.PENDING
)

enum class BookingStatus { PENDING, CONFIRMED, CANCELLED }

// ─── Cultural Content ─────────────────────────────────────────────────────────
data class KannadaPhrase(
    val kannada: String,
    val transliteration: String,
    val english: String
)

data class CultureCard(
    val emoji: String,
    val title: String,
    val body: String,
    val tip: String
)

fun defaultPhrases(): List<KannadaPhrase> = listOf(
    KannadaPhrase("ನಮಸ್ಕಾರ", "Namaskara", "Hello / Greetings"),
    KannadaPhrase("ಧನ್ಯವಾದ", "Dhanyavada", "Thank you"),
    KannadaPhrase("ಊಟ ಚೆನ್ನಾಗಿದೆ", "Oota Channagide", "The food is delicious"),
    KannadaPhrase("ಸ್ವಲ್ಪ ನೀರು", "Svalpa Neeru", "A little water, please"),
    KannadaPhrase("ಎಷ್ಟು ಚಳಿ!", "Eshtu Chali!", "So cold!"),
    KannadaPhrase("ಬನ್ನಿ ಕೂರಿ", "Banni Koori", "Please come, sit")
)

fun defaultCultureCards(): List<CultureCard> = listOf(
    CultureCard("🙏", "How to greet your host",
        "A simple Namaskara with palms folded goes a long way. Use both hands when receiving food or gifts — it shows deep respect.",
        "\"Namaskara\" — the most universal and warm greeting across Karnataka."),
    CultureCard("👕", "What to wear in the village",
        "Lightweight cotton clothing is ideal. Cover knees and shoulders when visiting temples or elders' homes.",
        "Carry a dupatta or scarf — a versatile respectful accessory for any gender."),
    CultureCard("🍽", "Dining etiquette",
        "Meals are often served on banana leaves. Eat with your right hand — it's traditional. The host may insist on second servings.",
        "Always compliment the food — \"Thumba channagide!\" means \"Very tasty!\""),
    CultureCard("🌄", "Village timing & rhythms",
        "Village life starts at sunrise — typically 5:30 AM. Embrace the rhythm, attend the morning milking or chai ritual.",
        "Bring a torch/flashlight — paths can be unlit at night. Load offline maps before arriving.")
)

// ─── Sample Data ──────────────────────────────────────────────────────────────
fun sampleFarmStays(): List<FarmStay> = listOf(
    FarmStay("1", "Krishnapur Organic Farm", "Sakleshpur", "Hassan",
        "A lush coffee and pepper estate nestled in the Western Ghats.",
        850, 92, true, "", listOf("Cow Milking", "Local Cooking", "Birdwatching"), 4.8f, 34,
        "Ramu Gowda", "+91 94480 12345"),
    FarmStay("2", "Malnad Valley Homestay", "Agumbe", "Shivamogga",
        "Located in the Cherrapunji of the South — unmatched rainforest experience.",
        1100, 88, true, "", listOf("Birdwatching", "Honey Harvest", "Local Cooking"), 4.6f, 21,
        "Latha Bhat", "+91 98450 67890"),
    FarmStay("3", "Red Soil Heritage Home", "Hampi", "Ballari",
        "Stay among ancient ruins and vast paddy fields. Experience the Vijayanagara legacy.",
        650, 79, false, "", listOf("Field Plowing", "Cow Milking", "Local Cooking"), 4.2f, 12,
        "Basavaraj", "+91 99001 11223"),
    FarmStay("4", "Coorg Coffee Estate Stay", "Madikeri", "Kodagu",
        "Pick coffee cherries, taste fresh honey, and enjoy authentic Kodava cuisine.",
        1350, 95, true, "", listOf("Honey Harvest", "Local Cooking", "Birdwatching"), 4.9f, 58,
        "Kavitha Thimmaiah", "+91 80004 55667"),
    FarmStay("5", "Tungabhadra River Farm", "Hospet", "Vijayanagara",
        "A serene riverside farm. Learn traditional plowing and watch the Tungabhadra sunset.",
        720, 81, true, "", listOf("Field Plowing", "Cow Milking"), 4.4f, 19,
        "Manjunath Reddy", "+91 97310 88990")
)
