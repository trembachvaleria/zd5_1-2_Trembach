package com.example.zd5_2_trembach.data

object StoreRepository {
    val stores = listOf(
        Product(
            id = 1,
            name = "Пятёрочка",
            address = "ул. Первомайская, 73",
            phone = "+7 (999) 111-22-33",
            workingHours = "08:00 - 23:00",
            description = "Удобный магазин у дома. Свежие продукты, выпечка, скидки по карте.",
            rating = 4.5f
        ),
        Product(
            id = 2,
            name = "Магнит",
            address = "пр. Мира, 25",
            phone = "+7 (999) 444-55-66",
            workingHours = "07:00 - 00:00",
            description = "Большой выбор товаров, акции каждый день, собственная пекарня.",
            rating = 4.2f
        ),
        Product(
            id = 3,
            name = "Перекрёсток",
            address = "ул. Гагарина, 5",
            phone = "+7 (999) 777-88-99",
            workingHours = "Круглосуточно",
            description = "Супермаркет с широким ассортиментом. Отдел готовой еды и кулинария.",
            rating = 4.8f
        )
    )
}
