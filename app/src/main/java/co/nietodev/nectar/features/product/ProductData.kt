package co.nietodev.nectar.features.product

import co.nietodev.nectar.R

object ProductData {


    val details: Map<String, ProductDetail> = mapOf(
        "1" to ProductDetail(
            id = "1",
            name = "Organic Bananas",
            unit = "7pcs, Priceg",
            price = 4.99,
            imageRes = R.drawable.banana,
            description = "Bananas are rich in potassium and fiber. They support muscle function and provide quick energy."
        ),
        "2" to ProductDetail(
            id = "2",
            name = "Naturel Red Apple",
            unit = "1kg, Price",
            price = 4.99,
            imageRes = R.drawable.apples,
            description = "Apples are nutritious. Apples may be good for weight loss and heart health as part of a varied diet.",
            rating = 5
        ),
        "3" to ProductDetail(
            id = "3",
            name = "Bell Pepper Red",
            unit = "1kg, Priceg",
            price = 4.99,
            imageRes = R.drawable.bellredpeper,
            description = "Red bell peppers are high in vitamin C and antioxidants. Great for salads, stir‑fries and roasting."
        ),
        "4" to ProductDetail(
            id = "4",
            name = "Ginger",
            unit = "250gm, Priceg",
            price = 4.99,
            imageRes = R.drawable.ginger,
            description = "Ginger supports digestion and has anti‑inflammatory compounds. Perfect for teas and marinades."
        ),
        "5" to ProductDetail(
            id = "5",
            name = "Beef Bone",
            unit = "1kg, Priceg",
            price = 4.99,
            imageRes = R.drawable.beefbone,
            description = "Beef bones are ideal for broths and soups. Long simmering releases collagen for a rich stock."
        ),
        "6" to ProductDetail(
            id = "6",
            name = "Broiler Chicken",
            unit = "1kg, Priceg",
            price = 4.99,
            imageRes = R.drawable.chicken,
            description = "Tender and versatile chicken for roasting, grilling or stews. High in protein and delicious."
        )
    )

    fun detailOf(id: String): ProductDetail = details[id] ?: details.getValue("2") // default: apple
}
