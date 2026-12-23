package com.example.floral_charm

public object FlowerDataSource {
    public fun getFlowerTypes(): List<FlowerType> {
        return listOf(
            FlowerType(
                id = 1,
                name = "🌹 Розы",
                description = "Королева цветов с множеством разновидностей",
                imageUrl = "Rose/Rosemain.jpg",
                categories = listOf(
                    FlowerCategory(
                        id = 1,
                        name = "🌸 Пионовидные розы",
                        description = "Крупные, густомахровые бутоны, напоминают пионы; популярны для букетов и сада",
                        imageUrl = "Rose/Peony-shaped-roses/Juliet.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 101,
                                name = "Juliet (Джульетта)",
                                description = "Золотисто-абрикосовая роза, крупные плотные бутоны, сильный фруктово-цветочный аромат, устойчивый к дождю",
                                imageUrl = "Rose/Peony-shaped-roses/Juliet.jpg",
                                color = "Золотисто-абрикосовый",
                                characteristics = listOf("Крупные бутоны", "Плотная структура", "Пионовидная форма"),
                                flowering = "Повторное цветение",
                                fragrance = "Сильный фруктово-цветочный",
                                resistance = "Устойчивая к дождю"
                            ),
                            FlowerVariety(
                                id = 102,
                                name = "Keira (Кира)",
                                description = "Кремово-розовая с нежным оттенком, густомахровая, декоративная в саду, среднеустойчивая к болезням",
                                imageUrl = "Rose/Peony-shaped-roses/Keira.jpg",
                                color = "Кремово-розовый",
                                characteristics = listOf("Густомахровая", "Декоративная", "Пионовидная"),
                                flowering = "Повторное цветение",
                                fragrance = "Средний аромат",
                                resistance = "Среднеустойчивая к болезням"
                            ),
                            FlowerVariety(
                                id = 103,
                                name = "Patience (Пейшенс)",
                                description = "Мягкий абрикосовый цвет, классическая форма пионовидного бутона, цветёт повторно летом",
                                imageUrl = "Rose/Peony-shaped-roses/Patience.jpg",
                                color = "Мягкий абрикосовый",
                                characteristics = listOf("Классическая форма", "Пионовидный бутон", "Романтичная"),
                                flowering = "Повторное цветение летом",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 104,
                                name = "Darcey Bussell (Дарси Бассел)",
                                description = "Чисто белая или слегка кремовая, аромат легкий, крупные цветки, изысканная в садовых композициях",
                                imageUrl = "Rose/Peony-shaped-roses/DarceyBussell.jpg",
                                color = "Чисто белый/кремовый",
                                characteristics = listOf("Крупные цветки", "Изысканная", "Махровая"),
                                flowering = "Продолжительное",
                                fragrance = "Легкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 105,
                                name = "O'Hara Rose",
                                description = "Насыщенный розовый (Пинк) или белый (Уайт) цвет, плотные махровые бутоны, аромат слабый",
                                imageUrl = "Rose/Peony-shaped-roses/OHara-Rose.jpg",
                                color = "Насыщенный розовый",
                                characteristics = listOf("Плотные бутоны", "Махровая", "Декоративная"),
                                flowering = "Повторное цветение",
                                fragrance = "Слабый аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 106,
                                name = "Peony Pink Eden (Эден Пинк)",
                                description = "Светло-розовая с кремовым центром, густомахровая, очень романтичная, цветет с конца весны до осени",
                                imageUrl = "Rose/Peony-shaped-roses/Peony-Pink-Eden.jpg",
                                color = "Светло-розовый с кремовым",
                                characteristics = listOf("Густомахровая", "Романтичная", "Пышная"),
                                flowering = "С конца весны до осени",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 107,
                                name = "Princess Miyuki",
                                description = "Белая с лёгким розовым оттенком, махровая, аромат тонкий, повторно цветёт",
                                imageUrl = "Rose/Peony-shaped-roses/Princess-Miyuki.jpg",
                                color = "Белая с розовым оттенком",
                                characteristics = listOf("Махровая", "Нежная", "Элегантная"),
                                flowering = "Повторное цветение",
                                fragrance = "Тонкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 108,
                                name = "Princess Hitomi",
                                description = "Кремово-розовая, пионовидная, крупные бутоны, аромат умеренный",
                                imageUrl = "Rose/Peony-shaped-roses/Princess-Hitomi.jpg",
                                color = "Кремово-розовый",
                                characteristics = listOf("Пионовидная", "Крупные бутоны", "Декоративная"),
                                flowering = "Повторное цветение",
                                fragrance = "Умеренный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 109,
                                name = "Romantic Antike",
                                description = "Старинный стиль, кремово-персиковый, аромат сильный, цветение продолжительное",
                                imageUrl = "Rose/Peony-shaped-roses/Romantic-Antike.jpg",
                                color = "Кремово-персиковый",
                                characteristics = listOf("Старинный стиль", "Сильный аромат", "Романтичная"),
                                flowering = "Продолжительное",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 110,
                                name = "Caramel Antike",
                                description = "Уникальный карамельно-абрикосовый оттенок, густые бутоны, повторное цветение",
                                imageUrl = "Rose/Peony-shaped-roses/Caramel-Antike.jpg",
                                color = "Карамельно-абрикосовый",
                                characteristics = listOf("Уникальный оттенок", "Густые бутоны", "Повторное цветение"),
                                flowering = "Повторное цветение",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 2,
                        name = "🌹 Классические розы",
                        description = "Чайно-гибридные розы с длинным стеблем и классической формой бутона",
                        imageUrl = "Rose/Classic-roses/Avalanche.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 201,
                                name = "High & Magic",
                                description = "Розово-красная, крупный плотный бутон, эффектная форма, хорошо держится в срезке, аромат умеренный, повторное цветение с раннего лета до осени",
                                imageUrl = "Rose/Classic-roses/High-Magic.jpg",
                                color = "Розово-красный",
                                characteristics = listOf("Крупный бутон", "Эффектная форма", "Длинный стебель"),
                                flowering = "Повторное с лета до осени",
                                fragrance = "Умеренный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 202,
                                name = "Avalanche",
                                description = "Чисто белая, крупные высокие цветки, прочные лепестки, идеальна для букетов и свадебных композиций, аромат легкий",
                                imageUrl = "Rose/Classic-roses/Avalanche.jpg",
                                color = "Чисто белый",
                                characteristics = listOf("Крупные цветки", "Прочные лепестки", "Идеальна для букетов"),
                                flowering = "Продолжительное",
                                fragrance = "Легкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 203,
                                name = "Vendela",
                                description = "Кремово-белая, махровая, цветки плотные и крупные, долго держится в срезке, аромат нежный, подходит для садовых композиций",
                                imageUrl = "Rose/Classic-roses/Vendela.jpg",
                                color = "Кремово-белый",
                                characteristics = listOf("Махровая", "Плотные цветки", "Долго держится в срезке"),
                                flowering = "Продолжительное",
                                fragrance = "Нежный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 204,
                                name = "Aqua",
                                description = "Бледно-голубовато-розовая (очень светлый тон), крупные чашевидные бутоны, декоративная в саду и букетах, аромат слабый",
                                imageUrl = "Rose/Classic-roses/Aqua.jpg",
                                color = "Бледно-голубовато-розовый",
                                characteristics = listOf("Крупные бутоны", "Чашевидная форма", "Декоративная"),
                                flowering = "Повторное цветение",
                                fragrance = "Слабый аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 205,
                                name = "Jumilia",
                                description = "Насыщенно-розовая, крупные густомахровые бутоны, аромат средний, цветение повторное, стойкая к дождю",
                                imageUrl = "Rose/Classic-roses/Jumilia.jpg",
                                color = "Насыщенно-розовый",
                                characteristics = listOf("Густомахровая", "Крупные бутоны", "Стойкая к дождю"),
                                flowering = "Повторное цветение",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 206,
                                name = "Escimo",
                                description = "Белоснежная, плотные прямостоячие цветки, аромат слабый, высокая устойчивость к заболеваниям и непогоде, долго держится в вазе",
                                imageUrl = "Rose/Classic-roses/Escimo.jpg",
                                color = "Белоснежный",
                                characteristics = listOf("Плотные цветки", "Прямостоячие", "Устойчивая к непогоде"),
                                flowering = "Продолжительное",
                                fragrance = "Слабый аромат",
                                resistance = "Высокая устойчивость"
                            ),
                            FlowerVariety(
                                id = 207,
                                name = "Freedom",
                                description = "Классическая роза с элегантной формой бутона",
                                imageUrl = "Rose/Classic-roses/Freedom.jpg",
                                color = "Классический красный",
                                characteristics = listOf("Элегантная форма", "Классический стиль", "Долговечная"),
                                flowering = "Повторное цветение",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 208,
                                name = "Mondial",
                                description = "Белая роза с изящными лепестками",
                                imageUrl = "Rose/Classic-roses/Mondial.jpg",
                                color = "Белый",
                                characteristics = listOf("Изящные лепестки", "Нежная", "Элегантная"),
                                flowering = "Продолжительное",
                                fragrance = "Легкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 209,
                                name = "Red Naomi",
                                description = "Насыщенная красная роза с бархатными лепестками",
                                imageUrl = "Rose/Classic-roses/Red-Naomi.jpg",
                                color = "Насыщенный красный",
                                characteristics = listOf("Бархатные лепестки", "Насыщенный цвет", "Роскошная"),
                                flowering = "Повторное цветение",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 210,
                                name = "White Naomi",
                                description = "Белая роза с безупречной формой бутона",
                                imageUrl = "Rose/Classic-roses/White-Naomi.jpg",
                                color = "Белый",
                                characteristics = listOf("Безупречная форма", "Чистый цвет", "Элегантная"),
                                flowering = "Продолжительное",
                                fragrance = "Нежный аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 3,
                        name = "🌿 Спрей-розы",
                        description = "Кустовые розы с несколькими бутонами на стебле",
                        imageUrl = "Rose/Spray-roses/Princess.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 301,
                                name = "Princess",
                                description = "Мини-пионовидная, нежно-розовая, маленькие аккуратные бутоны, декоративная в горшках и миксбордерах",
                                imageUrl = "Rose/Spray-roses/Princess.jpg",
                                color = "Нежно-розовый",
                                characteristics = listOf("Миниатюрная", "Пионовидная", "Аккуратные бутоны"),
                                flowering = "Обильное",
                                fragrance = "Слабый аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 302,
                                name = "Mimi Eden",
                                description = "Светло-розовая с кремовым оттенком, густомахровая, небольшие кусты, аромат слабый, хорошо подходит для композиций",
                                imageUrl = "Rose/Spray-roses/Mimi-Eden.jpg",
                                color = "Светло-розовый с кремовым",
                                characteristics = listOf("Густомахровая", "Небольшие кусты", "Компактная"),
                                flowering = "Повторное цветение",
                                fragrance = "Слабый аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 303,
                                name = "Snowflake",
                                description = "Белая, миниатюрная, пышная, цветение обильное и продолжительное, идеальна для бордюров и контейнеров",
                                imageUrl = "Rose/Spray-roses/Snowflake.jpg",
                                color = "Белый",
                                characteristics = listOf("Миниатюрная", "Пышная", "Обильное цветение"),
                                flowering = "Продолжительное",
                                fragrance = "Слабый аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 304,
                                name = "Majolica",
                                description = "Розово-кремовая, пышные бутоны, декоративная, аромат умеренный, цветет волнообразно",
                                imageUrl = "Rose/Spray-roses/Majolica.jpg",
                                color = "Розово-кремовый",
                                characteristics = listOf("Пышные бутоны", "Декоративная", "Кустовой тип"),
                                flowering = "Волнообразное",
                                fragrance = "Умеренный аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 4,
                        name = "💖 Романтические розы",
                        description = "Похожи на английские розы с пионовидными формами",
                        imageUrl = "Rose/Romantic-roses/David-Austin-Rose-Collection.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 401,
                                name = "David Austin Rose Collection",
                                description = "Коллекция с множеством сортов, включая пионовидные формы, различные оттенки от белого до насыщенного розового и абрикосового, аромат варьируется от легкого до сильного, повторное цветение",
                                imageUrl = "Rose/Romantic-roses/David-Austin-Rose-Collection.jpg",
                                color = "Различные оттенки",
                                characteristics = listOf("Пионовидные формы", "Разнообразные оттенки", "Английский стиль"),
                                flowering = "Повторное цветение",
                                fragrance = "От легкого до сильного",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 402,
                                name = "Garden Spirit",
                                description = "Кремово-розовая, пышные густомахровые бутоны, аромат фруктово-цветочный, куст средний, цветение продолжительное",
                                imageUrl = "Rose/Romantic-roses/Garden-Spirit.jpg",
                                color = "Кремово-розовый",
                                characteristics = listOf("Пышные бутоны", "Густомахровая", "Фруктово-цветочный аромат"),
                                flowering = "Продолжительное",
                                fragrance = "Фруктово-цветочный",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 403,
                                name = "Wedding Spirit",
                                description = "Белая с кремовым оттенком, идеальна для свадебных букетов, аромат мягкий, цветение повторное, форма пионовидная",
                                imageUrl = "Rose/Romantic-roses/Wedding-Spirit.jpg",
                                color = "Белый с кремовым",
                                characteristics = listOf("Пионовидная форма", "Идеальна для букетов", "Романтичная"),
                                flowering = "Повторное цветение",
                                fragrance = "Мягкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 5,
                        name = "🌺 Розы-камелии",
                        description = "Розы с камелиевидной формой бутона",
                        imageUrl = "Rose/Camellia-roses/Pink-Majolica.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 501,
                                name = "Pink Majolica",
                                description = "Светло-розовая, камелиевидная форма бутона, куст компактный, цветение обильное и продолжительное, аромат слабый",
                                imageUrl = "Rose/Camellia-roses/Pink-Majolica.jpg",
                                color = "Светло-розовый",
                                characteristics = listOf("Камелиевидная форма", "Компактный куст", "Обильное цветение"),
                                flowering = "Обильное и продолжительное",
                                fragrance = "Слабый аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 502,
                                name = "Romantic Pink",
                                description = "Насыщенно-розовая, густомахровая, форма цветка круглая и пышная, аромат умеренный, подходит для садовых композиций",
                                imageUrl = "Rose/Camellia-roses/Romantic-Pink.jpg",
                                color = "Насыщенно-розовый",
                                characteristics = listOf("Густомахровая", "Круглая форма", "Пышная"),
                                flowering = "Продолжительное",
                                fragrance = "Умеренный аромат",
                                resistance = "Хорошая"
                            )
                        )
                    )
                )
            ),
            FlowerType(
                id = 2,
                name = "🌸 Лилии",
                description = "Крупные изящные цветки с насыщенным ароматом",
                imageUrl = "Lilium/Oriental/Stargazer.jpg",
                categories = listOf(
                    FlowerCategory(
                        id = 6,
                        name = "🌿 Азиатские гибриды",
                        description = "Неприхотливые, без сильного запаха, раннее цветение, разнообразие окраски",
                        imageUrl = "Lilium/Asiatic/Navona.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 601,
                                name = "Navona",
                                description = "Чисто белая, крупные цветки, устойчива к непогоде, популярна для букетов",
                                imageUrl = "Lilium/Asiatic/Navona.jpg",
                                color = "Чисто белый",
                                characteristics = listOf("Крупные цветки", "Устойчивая", "Раннее цветение"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 602,
                                name = "Lollypop",
                                description = "Бело-розовая, кончики насыщенные, форма классическая, цветение летнее",
                                imageUrl = "Lilium/Asiatic/Lollypop.jpg",
                                color = "Бело-розовый",
                                characteristics = listOf("Двухцветная", "Классическая форма", "Яркая"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 603,
                                name = "Matrix",
                                description = "Насыщенно-красная, компактная, эффектно смотрится в саду и контейнерах",
                                imageUrl = "Lilium/Asiatic/Matrix.jpg",
                                color = "Насыщенно-красный",
                                characteristics = listOf("Компактная", "Эффектная", "Для контейнеров"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 604,
                                name = "Landini",
                                description = "Глубокий бордово-чёрный оттенок, декоративна, устойчивость высокая",
                                imageUrl = "Lilium/Asiatic/Landini.jpg",
                                color = "Бордово-чёрный",
                                characteristics = listOf("Тёмный оттенок", "Декоративная", "Устойчивая"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 605,
                                name = "Citronella",
                                description = "Ярко-жёлтая, поникающая форма, с лёгкими пятнышками, идеальна для сада",
                                imageUrl = "Lilium/Asiatic/Citronella.jpg",
                                color = "Ярко-жёлтый",
                                characteristics = listOf("Поникающая форма", "Пятнистая", "Для сада"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 7,
                        name = "🌹 Восточные гибриды",
                        description = "Крупные, ароматные, цветение позднее, предпочитают полутень",
                        imageUrl = "Lilium/Oriental/Stargazer.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 701,
                                name = "Stargazer",
                                description = "Ярко-розовая с белой каймой, сильный аромат, бутоны направлены вверх",
                                imageUrl = "Lilium/Oriental/Stargazer.jpg",
                                color = "Ярко-розовый с белой каймой",
                                characteristics = listOf("Сильный аромат", "Направленные бутоны", "Крупные"),
                                flowering = "Позднее",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 702,
                                name = "Casa Blanca",
                                description = "Чисто белая, элегантная, аромат насыщенный, популярна для свадебных букетов",
                                imageUrl = "Lilium/Oriental/Casa-Blanca.jpg",
                                color = "Чисто белый",
                                characteristics = listOf("Элегантная", "Насыщенный аромат", "Для свадеб"),
                                flowering = "Позднее",
                                fragrance = "Насыщенный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 703,
                                name = "Mona Lisa",
                                description = "Нежно-розовая, форма пионовидная, длительное цветение",
                                imageUrl = "Lilium/Oriental/Mona-Lisa.jpg",
                                color = "Нежно-розовый",
                                characteristics = listOf("Пионовидная форма", "Длительное цветение", "Нежная"),
                                flowering = "Позднее",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 704,
                                name = "Acapulco",
                                description = "Ярко-розовая, пышная, аромат средний, устойчива к заболеваниям",
                                imageUrl = "Lilium/Oriental/Acapulco.jpg",
                                color = "Ярко-розовый",
                                characteristics = listOf("Пышная", "Устойчивая", "Яркая"),
                                flowering = "Позднее",
                                fragrance = "Средний аромат",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 705,
                                name = "Salmon Star",
                                description = "Кораллово-абрикосовая, густомахровая, используется в премиальных букетах",
                                imageUrl = "Lilium/Oriental/Salmon-Star.jpg",
                                color = "Кораллово-абрикосовый",
                                characteristics = listOf("Густомахровая", "Премиальная", "Необычный оттенок"),
                                flowering = "Позднее",
                                fragrance = "Средний аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 8,
                        name = "🎺 Трубчатые гибриды",
                        description = "Удлинённая форма, направленные в стороны, сильный аромат, устойчивы к холоду",
                        imageUrl = "Lilium/TO1-hybrids/Regale.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 801,
                                name = "Regale",
                                description = "Белая с жёлтым центром, аромат яркий, классика садового оформления",
                                imageUrl = "Lilium/TO1-hybrids/Regale.jpg",
                                color = "Белый с жёлтым центром",
                                characteristics = listOf("Яркий аромат", "Классическая", "Трубчатая форма"),
                                flowering = "Летнее",
                                fragrance = "Яркий аромат",
                                resistance = "Устойчива к холоду"
                            ),
                            FlowerVariety(
                                id = 802,
                                name = "African Queen",
                                description = "Оранжевая, эффектная, цветение обильное",
                                imageUrl = "Lilium/TO1-hybrids/African-Queen.jpg",
                                color = "Оранжевый",
                                characteristics = listOf("Эффектная", "Обильное цветение", "Трубчатая форма"),
                                flowering = "Летнее",
                                fragrance = "Сильный аромат",
                                resistance = "Устойчива к холоду"
                            ),
                            FlowerVariety(
                                id = 803,
                                name = "Golden Splendor",
                                description = "Насыщенно-жёлтая, бутоны крупные, стойкая",
                                imageUrl = "Lilium/TO1-hybrids/Golden-Splendor.jpg",
                                color = "Насыщенно-жёлтый",
                                characteristics = listOf("Крупные бутоны", "Стойкая", "Трубчатая форма"),
                                flowering = "Летнее",
                                fragrance = "Сильный аромат",
                                resistance = "Устойчива к холоду"
                            ),
                            FlowerVariety(
                                id = 804,
                                name = "Pink Perfection",
                                description = "Розово-лиловая, ароматная, длительное цветение",
                                imageUrl = "Lilium/TO1-hybrids/Pink-Perfection.jpg",
                                color = "Розово-лиловый",
                                characteristics = listOf("Ароматная", "Длительное цветение", "Трубчатая форма"),
                                flowering = "Летнее",
                                fragrance = "Сильный аромат",
                                resistance = "Устойчива к холоду"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 9,
                        name = "🌼 LA-гибриды",
                        description = "Крупные цветы, без сильного запаха, хороши для срезки",
                        imageUrl = "Lilium/LA-hybrids/Royal-Sun.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 901,
                                name = "Royal Sun",
                                description = "Ярко-жёлтая, плотная форма бутона",
                                imageUrl = "Lilium/LA-hybrids/Royal-Sun.jpg",
                                color = "Ярко-жёлтый",
                                characteristics = listOf("Плотная форма", "Крупные цветы", "Для срезки"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 902,
                                name = "Ercolano",
                                description = "Белая, устойчивая, нежный внешний вид",
                                imageUrl = "Lilium/LA-hybrids/Ercolano.jpg",
                                color = "Белый",
                                characteristics = listOf("Устойчивая", "Нежный вид", "Для срезки"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 903,
                                name = "Samur",
                                description = "Розово-красная, эффектная, популярна для букетов",
                                imageUrl = "Lilium/LA-hybrids/Samur.jpg",
                                color = "Розово-красный",
                                characteristics = listOf("Эффектная", "Для букетов", "Крупные цветы"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 904,
                                name = "Donau",
                                description = "Абрикосово-лососевая, мягкий оттенок, долго держится",
                                imageUrl = "Lilium/LA-hybrids/Donau.jpg",
                                color = "Абрикосово-лососевый",
                                characteristics = listOf("Мягкий оттенок", "Долговечная", "Для срезки"),
                                flowering = "Летнее",
                                fragrance = "Без запаха",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 10,
                        name = "💎 OT-гибриды",
                        description = "Самые высокие, могут достигать 2,5 м, цветки XXL, сильный аромат",
                        imageUrl = "Lilium/TO2-hybrids/Conca-Or.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1001,
                                name = "Conca d'Or",
                                description = "Кремово-жёлтая, пионовидная форма, цветение продолжительное",
                                imageUrl = "Lilium/TO2-hybrids/Conca-Or.jpg",
                                color = "Кремово-жёлтый",
                                characteristics = listOf("Пионовидная форма", "Высокая", "Крупные цветки"),
                                flowering = "Продолжительное",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1002,
                                name = "Robina",
                                description = "Ярко-розовая, мощный стебель, устойчива к солнцу",
                                imageUrl = "Lilium/TO2-hybrids/Robina.jpg",
                                color = "Ярко-розовый",
                                characteristics = listOf("Мощный стебель", "Устойчивая к солнцу", "Высокая"),
                                flowering = "Летнее",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1003,
                                name = "Silk Road",
                                description = "Белая с розовым центром, крупные бутоны, повторное цветение",
                                imageUrl = "Lilium/TO2-hybrids/Silk-Road.png",
                                color = "Белый с розовым центром",
                                characteristics = listOf("Крупные бутоны", "Повторное цветение", "Высокая"),
                                flowering = "Повторное",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1004,
                                name = "Scheherazade",
                                description = "Бордово-жёлтая, старинный стиль, плотные лепестки",
                                imageUrl = "Lilium/TO2-hybrids/Scheherazade.jpg",
                                color = "Бордово-жёлтый",
                                characteristics = listOf("Старинный стиль", "Плотные лепестки", "Высокая"),
                                flowering = "Летнее",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 11,
                        name = "🌿 Мартагон гибриды",
                        description = "Цветки согнутые назад, напоминают тюрбан, теневыносливы",
                        imageUrl = "Lilium/Martagon/Album.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1101,
                                name = "Claude Shride",
                                description = "Бордовая с пятнами, декоративна в лесных зонах",
                                imageUrl = "Lilium/Martagon/Claude-Shride.jpg",
                                color = "Бордовый с пятнами",
                                characteristics = listOf("Пятнистая", "Теневыносливая", "Декоративная"),
                                flowering = "Летнее",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1102,
                                name = "Russian Morning",
                                description = "Насыщенный малиновый оттенок",
                                imageUrl = "Lilium/Martagon/Russian-Morning.jpg",
                                color = "Малиновый",
                                characteristics = listOf("Насыщенный цвет", "Теневыносливая", "Согнутые лепестки"),
                                flowering = "Летнее",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1103,
                                name = "Arabian Night",
                                description = "Тёмно-пурпурная, долго цветёт",
                                imageUrl = "Lilium/Martagon/Arabian-Night.jpg",
                                color = "Тёмно-пурпурный",
                                characteristics = listOf("Тёмный оттенок", "Долгое цветение", "Теневыносливая"),
                                flowering = "Долгое",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1104,
                                name = "Album",
                                description = "Чисто белая, изящная, нетребовательна",
                                imageUrl = "Lilium/Martagon/Album.jpg",
                                color = "Чисто белый",
                                characteristics = listOf("Изящная", "Нетребовательная", "Теневыносливая"),
                                flowering = "Летнее",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 12,
                        name = "🇺🇸 Американские гибриды",
                        description = "Экзотичные, пятнистые, иногда поникшие бутоны",
                        imageUrl = "Lilium/US-hybrids/Bellingham.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1201,
                                name = "Bellingham",
                                description = "Красно-оранжевая с точечными вкраплениями",
                                imageUrl = "Lilium/US-hybrids/Bellingham.jpg",
                                color = "Красно-оранжевый с вкраплениями",
                                characteristics = listOf("Пятнистая", "Экзотичная", "Поникшие бутоны"),
                                flowering = "Летнее",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1202,
                                name = "Afterglow",
                                description = "Оранжевая, цветение летнее, декоративна",
                                imageUrl = "Lilium/US-hybrids/Afterglow.jpg",
                                color = "Оранжевый",
                                characteristics = listOf("Декоративная", "Экзотичная", "Яркая"),
                                flowering = "Летнее",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    )
                )
            ),
            FlowerType(
                id = 3,
                name = "🌼 Нарциссы",
                description = "Весенние цветы с яркими трубчатыми венчиками",
                imageUrl = "Narcissus/Trumpet/Dutch-Master.jpg",
                categories = listOf(
                    FlowerCategory(
                        id = 13,
                        name = "🎺 Трубчатые нарциссы",
                        description = "Крупные цветки с длинной трубкой, равной или длиннее лепестков",
                        imageUrl = "Narcissus/Trumpet/Dutch-Master.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1301,
                                name = "Dutch Master",
                                description = "Ярко-жёлтый классический нарцисс, крупные цветки, раннее цветение",
                                imageUrl = "Narcissus/Trumpet/Dutch-Master.jpg",
                                color = "Ярко-жёлтый",
                                characteristics = listOf("Крупные цветки", "Раннее цветение", "Классический"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1302,
                                name = "Golden Harvest",
                                description = "Золотисто-жёлтый, мощные стебли, устойчив к непогоде",
                                imageUrl = "Narcissus/Trumpet/Golden-Harvest.jpg",
                                color = "Золотисто-жёлтый",
                                characteristics = listOf("Мощные стебли", "Устойчивый", "Золотистый"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 1303,
                                name = "Mount Hood",
                                description = "Белоснежный, элегантная форма, постепенно становится кремовым",
                                imageUrl = "Narcissus/Trumpet/Mount-Hood.jpg",
                                color = "Белоснежный",
                                characteristics = listOf("Элегантная форма", "Белоснежный", "Крупный"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 14,
                        name = "🌀 Цикламеновидные",
                        description = "Лепестки сильно отогнуты назад, цветки поникающие",
                        imageUrl = "Narcissus/Cyclamineus/February-Gold.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1401,
                                name = "February Gold",
                                description = "Золотисто-жёлтый, очень раннее цветение, изящная форма",
                                imageUrl = "Narcissus/Cyclamineus/February-Gold.jpg",
                                color = "Золотисто-жёлтый",
                                characteristics = listOf("Очень ранний", "Изящная форма", "Поникающий"),
                                flowering = "Очень ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1402,
                                name = "Jetfire",
                                description = "Ярко-жёлтый с оранжевой трубкой, контрастный, эффектный",
                                imageUrl = "Narcissus/Cyclamineus/Jetfire.jpg",
                                color = "Жёлтый с оранжевым",
                                characteristics = listOf("Контрастный", "Эффектный", "Яркий"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1403,
                                name = "Peeping Tom",
                                description = "Золотисто-жёлтый, длинная трубка, продолжительное цветение",
                                imageUrl = "Narcissus/Cyclamineus/Peeping-Tom.jpg",
                                color = "Золотисто-жёлтый",
                                characteristics = listOf("Длинная трубка", "Продолжительное цветение", "Изящный"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 15,
                        name = "🌺 Махровые нарциссы",
                        description = "Многослойные цветки с дополнительными лепестками",
                        imageUrl = "Narcissus/Double/Tahiti.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1501,
                                name = "Tahiti",
                                description = "Жёлтый с оранжево-красной серединой, пышный махровый цветок",
                                imageUrl = "Narcissus/Double/Tahiti.jpg",
                                color = "Жёлтый с оранжево-красным",
                                characteristics = listOf("Махровый", "Пышный", "Яркий"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1502,
                                name = "Cheerfulness",
                                description = "Кремово-белый, несколько цветков на стебле, ароматный",
                                imageUrl = "Narcissus/Double/Cheerfulness.jpg",
                                color = "Кремово-белый",
                                characteristics = listOf("Ароматный", "Несколько цветков", "Махровый"),
                                flowering = "Поздняя весна",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1503,
                                name = "Rip van Winkle",
                                description = "Звёздчатая форма, полностью махровый, миниатюрный",
                                imageUrl = "Narcissus/Double/Rip-van-Winkle.jpg",
                                color = "Ярко-жёлтый",
                                characteristics = listOf("Звёздчатая форма", "Миниатюрный", "Полностью махровый"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 16,
                        name = "🥛 Крупночашечковые",
                        description = "Трубка составляет более трети длины лепестков",
                        imageUrl = "Narcissus/Large-Cupped/Carlton.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1601,
                                name = "Carlton",
                                description = "Жёлтый с более тёмной жёлтой чашей, классический садовый нарцисс",
                                imageUrl = "Narcissus/Large-Cupped/Carlton.jpg",
                                color = "Жёлтый",
                                characteristics = listOf("Классический", "Садовый", "Надёжный"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 1602,
                                name = "Ice Follies",
                                description = "Белоснежные лепестки с бледно-жёлтой чашей, элегантный",
                                imageUrl = "Narcissus/Large-Cupped/Ice-Follies.jpg",
                                color = "Белый с жёлтым",
                                characteristics = listOf("Элегантный", "Крупный", "Белоснежный"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1603,
                                name = "Salome",
                                description = "Белоснежные лепестки с розово-лососевой чашей, нежный",
                                imageUrl = "Narcissus/Large-Cupped/Salome.jpg",
                                color = "Белый с розово-лососевым",
                                characteristics = listOf("Нежный", "Розовая чаша", "Элегантный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1604,
                                name = "Pink Charm",
                                description = "Белый с нежно-розовой чашей, романтичный",
                                imageUrl = "Narcissus/Large-Cupped/Pink-Charm.jpg",
                                color = "Белый с розовым",
                                characteristics = listOf("Романтичный", "Нежно-розовый", "Изящный"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 17,
                        name = "🍶 Мелкочашечковые",
                        description = "Трубка не более трети длины лепестков",
                        imageUrl = "Narcissus/Small-Cupped/Actaea.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1701,
                                name = "Actaea",
                                description = "Белоснежный с ярко-жёлтой чашей и красным ободком, изящный",
                                imageUrl = "Narcissus/Small-Cupped/Actaea.jpg",
                                color = "Белый с жёлтым и красным",
                                characteristics = listOf("Изящный", "Контрастный", "Аккуратный"),
                                flowering = "Поздняя весна",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1702,
                                name = "Barrett Browning",
                                description = "Белый с оранжево-красной чашей, миниатюрный",
                                imageUrl = "Narcissus/Small-Cupped/Barrett-Browning.jpg",
                                color = "Белый с оранжево-красным",
                                characteristics = listOf("Миниатюрный", "Яркий", "Компактный"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1703,
                                name = "Polar Ice",
                                description = "Чисто белый, изящная форма, холодостойкий",
                                imageUrl = "Narcissus/Small-Cupped/Polar-Ice.jpg",
                                color = "Чисто белый",
                                characteristics = listOf("Холодостойкий", "Изящный", "Чисто белый"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Высокая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 18,
                        name = "🌟 Триандрус гибриды",
                        description = "Поникающие цветки, несколько на стебле, изящные",
                        imageUrl = "Narcissus/Triandrus/Thalia.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 1801,
                                name = "Thalia",
                                description = "Чисто белый, несколько цветков на стебле, изящный",
                                imageUrl = "Narcissus/Triandrus/Thalia.jpg",
                                color = "Чисто белый",
                                characteristics = listOf("Изящный", "Несколько цветков", "Поникающий"),
                                flowering = "Поздняя весна",
                                fragrance = "Сильный аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1802,
                                name = "Hawera",
                                description = "Лимонно-жёлтый, миниатюрный, обильное цветение",
                                imageUrl = "Narcissus/Triandrus/Hawera.jpg",
                                color = "Лимонно-жёлтый",
                                characteristics = listOf("Миниатюрный", "Обильное цветение", "Нежный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 1803,
                                name = "Ice Wings",
                                description = "Белоснежный с широкими лепестками, элегантный",
                                imageUrl = "Narcissus/Triandrus/Ice-Wings.jpg",
                                color = "Белоснежный",
                                characteristics = listOf("Элегантный", "Широкие лепестки", "Поникающий"),
                                flowering = "Средняя весна",
                                fragrance = "Лёгкий аромат",
                                resistance = "Хорошая"
                            )
                        )
                    )
                )
            ),
            // В конец FlowerDataSource.kt, замените полностью раздел тюльпанов:
            FlowerType(
                id = 4,
                name = "🌷 Тюльпаны",
                description = "Весенние луковичные с разнообразными формами и окрасками",
                imageUrl = "Tulipa/Darwin-Hybrid/Apeldoorn.jpg",
                categories = listOf(
                    FlowerCategory(
                        id = 19,
                        name = "🌿 Ранние простые",
                        description = "Раннее цветение, классическая форма, невысокие",
                        imageUrl = "Tulipa/Single-Early/Apricot-Beauty.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 4001,
                                name = "Apricot Beauty",
                                description = "Абрикосово-розовый, нежный, декоративен для букетов",
                                imageUrl = "Tulipa/Single-Early/Apricot-Beauty.jpg",
                                color = "Абрикосово-розовый",
                                characteristics = listOf("Раннее цветение", "Нежный аромат", "Классическая форма"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4002,
                                name = "Yokohama",
                                description = "Ярко-жёлтый, устойчив к холодам",
                                imageUrl = "Tulipa/Single-Early/Yokohama.jpg",
                                color = "Ярко-жёлтый",
                                characteristics = listOf("Устойчив к холодам", "Яркий цвет", "Компактный"),
                                flowering = "Ранняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 4003,
                                name = "Christmas Dream",
                                description = "Розовый, цветёт очень рано",
                                imageUrl = "Tulipa/Single-Early/Christmas-Dream.jpg",
                                color = "Розовый",
                                characteristics = listOf("Очень раннее цветение", "Нежный цвет", "Для бордюров"),
                                flowering = "Очень ранняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 20,
                        name = "🌸 Махровые ранние",
                        description = "Пышные, напоминают мини-пионы, низкорослые",
                        imageUrl = "Tulipa/Double-Early/Monte-Carlo.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 4004,
                                name = "Monte Carlo",
                                description = "Насыщенно-жёлтый, густомахровый, эффектный",
                                imageUrl = "Tulipa/Double-Early/Monte-Carlo.jpg",
                                color = "Насыщенно-жёлтый",
                                characteristics = listOf("Густомахровый", "Эффектный", "Низкорослый"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4005,
                                name = "Foxtrot",
                                description = "Бело-розовый, изменения оттенка со временем",
                                imageUrl = "Tulipa/Double-Early/Foxtrot.jpg",
                                color = "Бело-розовый",
                                characteristics = listOf("Меняющийся оттенок", "Пышный", "Декоративный"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4006,
                                name = "Peach Blossom",
                                description = "Розовый, изысканный, хорошо смотрится в бордюрах",
                                imageUrl = "Tulipa/Double-Early/Peach-Blossom.jpg",
                                color = "Розовый",
                                characteristics = listOf("Изысканный", "Для бордюров", "Махровый"),
                                flowering = "Ранняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 21,
                        name = "🌷 Триумф",
                        description = "Средние сроки цветения, крупные бутоны, популярны для срезки",
                        imageUrl = "Tulipa/Triumph/Negrita.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 4007,
                                name = "Negrita",
                                description = "Насыщенно-пурпурный, эффектный",
                                imageUrl = "Tulipa/Triumph/Negrita.jpg",
                                color = "Насыщенно-пурпурный",
                                characteristics = listOf("Эффектный", "Крупные бутоны", "Для срезки"),
                                flowering = "Средняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4008,
                                name = "Barcelona",
                                description = "Фиолетово-розовый, стойкий",
                                imageUrl = "Tulipa/Triumph/Barcelona.jpg",
                                color = "Фиолетово-розовый",
                                characteristics = listOf("Стойкий", "Классическая форма", "Популярный"),
                                flowering = "Средняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 4009,
                                name = "Gavota",
                                description = "Бордовый с жёлтой каймой",
                                imageUrl = "Tulipa/Triumph/Gavota.jpg",
                                color = "Бордовый с жёлтой каймой",
                                characteristics = listOf("Двухцветный", "Контрастный", "Декоративный"),
                                flowering = "Средняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 22,
                        name = "🌼 Дарвиновы гибриды",
                        description = "Очень крупные цветки, устойчивые, высота до 60 см",
                        imageUrl = "Tulipa/Darwin-Hybrid/Apeldoorn.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 4010,
                                name = "Apeldoorn",
                                description = "Алый, классический",
                                imageUrl = "Tulipa/Darwin-Hybrid/Apeldoorn.jpg",
                                color = "Алый",
                                characteristics = listOf("Классический", "Крупные цветки", "Устойчивый"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 4011,
                                name = "Ollioules",
                                description = "Розовый с белым центром",
                                imageUrl = "Tulipa/Darwin-Hybrid/Ollioules.jpg",
                                color = "Розовый с белым центром",
                                characteristics = listOf("Двухцветный", "Крупный", "Элегантный"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Высокая"
                            ),
                            FlowerVariety(
                                id = 4012,
                                name = "Ad Rem",
                                description = "Оранжево-красный, яркий",
                                imageUrl = "Tulipa/Darwin-Hybrid/Ad-Rem.jpg",
                                color = "Оранжево-красный",
                                characteristics = listOf("Яркий", "Крупный", "Для сада"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Высокая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 23,
                        name = "🌸 Махровые поздние",
                        description = "Крупные, пионовидные, пышные, цветение позднее",
                        imageUrl = "Tulipa/Double-Late/Angelique.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 4013,
                                name = "Angelique",
                                description = "Нежно-розовый, романтичный",
                                imageUrl = "Tulipa/Double-Late/Angelique.jpg",
                                color = "Нежно-розовый",
                                characteristics = listOf("Романтичный", "Пионовидный", "Пышный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4014,
                                name = "Lilac Perfection",
                                description = "Сиренево-фиолетовый, густомахровый",
                                imageUrl = "Tulipa/Double-Late/Lilac-Perfection.jpg",
                                color = "Сиренево-фиолетовый",
                                characteristics = listOf("Густомахровый", "Необычный цвет", "Крупный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4015,
                                name = "Double Shirley",
                                description = "Бело-фиолетовый, меняет оттенок",
                                imageUrl = "Tulipa/Double-Late/Double-Shirley.jpg",
                                color = "Бело-фиолетовый",
                                characteristics = listOf("Меняющий оттенок", "Махровый", "Декоративный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4016,
                                name = "Mount Tacoma",
                                description = "Чисто-белый, густомахровый, напоминает пион",
                                imageUrl = "Tulipa/Double-Late/Mount-Tacoma.jpg",
                                color = "Чисто-белый",
                                characteristics = listOf("Густомахровый", "Пионовидный", "Белоснежный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4017,
                                name = "Wirosa",
                                description = "Ярко-красный, насыщенный, эффектный в срезке",
                                imageUrl = "Tulipa/Double-Late/Wirosa.jpg",
                                color = "Ярко-красный",
                                characteristics = listOf("Насыщенный цвет", "Для срезки", "Эффектный"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Хорошая"
                            ),
                            FlowerVariety(
                                id = 4018,
                                name = "Dream Touch",
                                description = "Пурпурно-фиолетовый с белой каймой, роскошный",
                                imageUrl = "Tulipa/Double-Late/Dream-Touch.jpg",
                                color = "Пурпурно-фиолетовый с белой каймой",
                                characteristics = listOf("Роскошный", "Контрастный", "Крупный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Хорошая"
                            )
                        )
                    ),
                    FlowerCategory(
                        id = 24,
                        name = "🦜 Попугайные",
                        description = "Волнистые лепестки, необычные, часто асимметричные",
                        imageUrl = "Tulipa/Parrot/Estella-Rijnveld.jpg",
                        varieties = listOf(
                            FlowerVariety(
                                id = 4019,
                                name = "Black Parrot",
                                description = "Тёмно-бордовый, почти черный",
                                imageUrl = "Tulipa/Parrot/Black-Parrot.jpg",
                                color = "Тёмно-бордовый",
                                characteristics = listOf("Тёмный цвет", "Волнистые лепестки", "Экзотичный"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Средняя"
                            ),
                            FlowerVariety(
                                id = 4020,
                                name = "Apricot Parrot",
                                description = "Абрикосовый с прожилками",
                                imageUrl = "Tulipa/Parrot/Apricot-Parrot.jpg",
                                color = "Абрикосовый",
                                characteristics = listOf("Прожилки", "Нежный цвет", "Декоративный"),
                                flowering = "Поздняя весна",
                                fragrance = "Лёгкий",
                                resistance = "Средняя"
                            ),
                            FlowerVariety(
                                id = 4021,
                                name = "Estella Rijnveld",
                                description = "Красно-белый, очень декоративный",
                                imageUrl = "Tulipa/Parrot/Estella-Rijnveld.jpg",
                                color = "Красно-белый",
                                characteristics = listOf("Очень декоративный", "Контрастный", "Волнистый"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Средняя"
                            ),
                            FlowerVariety(
                                id = 4022,
                                name = "Flaming Parrot",
                                description = "Жёлто-красный полосатый, яркий",
                                imageUrl = "Tulipa/Parrot/Flaming-Parrot.jpg",
                                color = "Жёлто-красный полосатый",
                                characteristics = listOf("Полосатый", "Яркий", "Эффектный"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Средняя"
                            ),
                            FlowerVariety(
                                id = 4023,
                                name = "Blue Parrot",
                                description = "Сиренево-голубоватый, необычный оттенок",
                                imageUrl = "Tulipa/Parrot/Blue-Parrot.jpg",
                                color = "Сиренево-голубоватый",
                                characteristics = listOf("Необычный оттенок", "Волнистый", "Редкий"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Средняя"
                            ),
                            FlowerVariety(
                                id = 4024,
                                name = "Texas Flame",
                                description = "Красный с жёлтым, лепестки закручены, эффект пламенный",
                                imageUrl = "Tulipa/Parrot/Texas-Flame.jpg",
                                color = "Красный с жёлтым",
                                characteristics = listOf("Пламенный эффект", "Закрученные лепестки", "Экзотичный"),
                                flowering = "Поздняя весна",
                                fragrance = "Отсутствует",
                                resistance = "Средняя"
                            )
                        )
                    )
                )
            )
        )
    }
}