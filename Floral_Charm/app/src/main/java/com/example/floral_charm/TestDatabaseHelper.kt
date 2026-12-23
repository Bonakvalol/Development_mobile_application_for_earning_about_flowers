package com.example.floral_charm

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class TestDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "flower_tests.db"
        private const val DATABASE_VERSION = 2

        const val TABLE_QUESTIONS = "test_questions"
        const val COLUMN_ID = "id"
        const val COLUMN_FLOWER_TYPE_ID = "flower_type_id"
        const val COLUMN_FLOWER_CATEGORY_ID = "flower_category_id"
        const val COLUMN_QUESTION = "question"
        const val COLUMN_OPTIONS = "options"
        const val COLUMN_CORRECT_ANSWER_INDEX = "correct_answer_index"
        const val COLUMN_EXPLANATION = "explanation"
        const val COLUMN_DIFFICULTY = "difficulty"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_QUESTIONS (
                $COLUMN_ID INTEGER PRIMARY KEY,
                $COLUMN_FLOWER_TYPE_ID INTEGER NOT NULL,
                $COLUMN_FLOWER_CATEGORY_ID INTEGER,
                $COLUMN_QUESTION TEXT NOT NULL,
                $COLUMN_OPTIONS TEXT NOT NULL,
                $COLUMN_CORRECT_ANSWER_INDEX INTEGER NOT NULL,
                $COLUMN_EXPLANATION TEXT NOT NULL,
                $COLUMN_DIFFICULTY TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
        insertSampleData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_QUESTIONS")
        onCreate(db)
    }

    private fun insertSampleData(db: SQLiteDatabase) {
        // 🌷 ВОПРОСЫ ДЛЯ ТЮЛЬПАНОВ (FlowerTypeId = 4)

        // 🌿 Ранние простые (CategoryId = 19)
        insertQuestion(db, TestQuestion(
            id = 46,
            flowerTypeId = 4,
            flowerCategoryId = 19,
            question = "Какой тюльпан имеет абрикосово-розовый цвет и нежный аромат?",
            options = listOf("Apricot Beauty", "Yokohama", "Christmas Dream", "Negrita"),
            correctAnswerIndex = 0,
            explanation = "Apricot Beauty - ранний простой тюльпан абрикосово-розового цвета, нежный и декоративный для букетов.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 47,
            flowerTypeId = 4,
            flowerCategoryId = 19,
            question = "Какой тюльпан цветёт очень рано весной?",
            options = listOf("Christmas Dream", "Apricot Beauty", "Yokohama", "Monte Carlo"),
            correctAnswerIndex = 0,
            explanation = "Christmas Dream - розовый тюльпан с очень ранним цветением.",
            difficulty = "easy"
        ))

        // 🌸 Махровые ранние (CategoryId = 20)
        insertQuestion(db, TestQuestion(
            id = 48,
            flowerTypeId = 4,
            flowerCategoryId = 20,
            question = "Какой махровый ранний тюльпан насыщенно-жёлтого цвета?",
            options = listOf("Monte Carlo", "Foxtrot", "Peach Blossom", "Angelique"),
            correctAnswerIndex = 0,
            explanation = "Monte Carlo - насыщенно-жёлтый махровый ранний тюльпан, эффектный и густомахровый.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 49,
            flowerTypeId = 4,
            flowerCategoryId = 20,
            question = "Какой махровый тюльпан имеет бело-розовый цвет?",
            options = listOf("Foxtrot", "Monte Carlo", "Peach Blossom", "Lilac Perfection"),
            correctAnswerIndex = 0,
            explanation = "Foxtrot - бело-розовый махровый тюльпан, меняющий оттенок со временем.",
            difficulty = "medium"
        ))

        // 🌷 Триумф (CategoryId = 21)
        insertQuestion(db, TestQuestion(
            id = 50,
            flowerTypeId = 4,
            flowerCategoryId = 21,
            question = "Какой тюльпан триумф имеет насыщенно-пурпурный цвет?",
            options = listOf("Negrita", "Barcelona", "Gavota", "Apeldoorn"),
            correctAnswerIndex = 0,
            explanation = "Negrita - насыщенно-пурпурный тюльпан триумф с эффектными крупными бутонами.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 51,
            flowerTypeId = 4,
            flowerCategoryId = 21,
            question = "Какой тюльпан имеет бордовый цвет с жёлтой каймой?",
            options = listOf("Gavota", "Negrita", "Barcelona", "Ad Rem"),
            correctAnswerIndex = 0,
            explanation = "Gavota - бордовый тюльпан с жёлтой каймой, контрастный и декоративный.",
            difficulty = "medium"
        ))

        // 🌼 Дарвиновы гибриды (CategoryId = 22)
        insertQuestion(db, TestQuestion(
            id = 52,
            flowerTypeId = 4,
            flowerCategoryId = 22,
            question = "Какой дарвинов гибрид имеет алый классический цвет?",
            options = listOf("Apeldoorn", "Ollioules", "Ad Rem", "Texas Flame"),
            correctAnswerIndex = 0,
            explanation = "Apeldoorn - классический алый дарвинов гибрид с очень крупными цветками.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 53,
            flowerTypeId = 4,
            flowerCategoryId = 22,
            question = "Какой тюльпан имеет розовый цвет с белым центром?",
            options = listOf("Ollioules", "Apeldoorn", "Ad Rem", "Angelique"),
            correctAnswerIndex = 0,
            explanation = "Ollioules - розовый тюльпан с белым центром, элегантный и двухцветный.",
            difficulty = "medium"
        ))

        // 🌸 Махровые поздние (CategoryId = 23)
        insertQuestion(db, TestQuestion(
            id = 54,
            flowerTypeId = 4,
            flowerCategoryId = 23,
            question = "Какой махровый поздний тюльпан нежно-розового цвета?",
            options = listOf("Angelique", "Lilac Perfection", "Double Shirley", "Mount Tacoma"),
            correctAnswerIndex = 0,
            explanation = "Angelique - нежно-розовый романтичный махровый поздний тюльпан пионовидной формы.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 55,
            flowerTypeId = 4,
            flowerCategoryId = 23,
            question = "Какой тюльпан имеет сиренево-фиолетовый цвет?",
            options = listOf("Lilac Perfection", "Angelique", "Double Shirley", "Mount Tacoma"),
            correctAnswerIndex = 0,
            explanation = "Lilac Perfection - сиренево-фиолетовый густомахровый тюльпан.",
            difficulty = "medium"
        ))

        insertQuestion(db, TestQuestion(
            id = 56,
            flowerTypeId = 4,
            flowerCategoryId = 23,
            question = "Какой тюльпан полностью белый и напоминает пион?",
            options = listOf("Mount Tacoma", "Angelique", "Lilac Perfection", "Double Shirley"),
            correctAnswerIndex = 0,
            explanation = "Mount Tacoma - чисто-белый густомахровый тюльпан, напоминающий пион.",
            difficulty = "medium"
        ))

        // 🦜 Попугайные (CategoryId = 24)
        insertQuestion(db, TestQuestion(
            id = 57,
            flowerTypeId = 4,
            flowerCategoryId = 24,
            question = "Какой попугайный тюльпан имеет тёмно-бордовый, почти черный цвет?",
            options = listOf("Black Parrot", "Apricot Parrot", "Estella Rijnveld", "Blue Parrot"),
            correctAnswerIndex = 0,
            explanation = "Black Parrot - экзотичный тёмно-бордовый попугайный тюльпан с волнистыми лепестками.",
            difficulty = "medium"
        ))

        insertQuestion(db, TestQuestion(
            id = 58,
            flowerTypeId = 4,
            flowerCategoryId = 24,
            question = "Какой тюльпан имеет красно-белый полосатый окрас?",
            options = listOf("Estella Rijnveld", "Black Parrot", "Apricot Parrot", "Flaming Parrot"),
            correctAnswerIndex = 0,
            explanation = "Estella Rijnveld - очень декоративный красно-белый попугайный тюльпан.",
            difficulty = "medium"
        ))

        insertQuestion(db, TestQuestion(
            id = 59,
            flowerTypeId = 4,
            flowerCategoryId = 24,
            question = "Какой тюльпан имеет жёлто-красный полосатый окрас?",
            options = listOf("Flaming Parrot", "Estella Rijnveld", "Black Parrot", "Texas Flame"),
            correctAnswerIndex = 0,
            explanation = "Flaming Parrot - яркий жёлто-красный полосатый попугайный тюльпан.",
            difficulty = "medium"
        ))

        insertQuestion(db, TestQuestion(
            id = 60,
            flowerTypeId = 4,
            flowerCategoryId = 24,
            question = "Какой тюльпан имеет сиренево-голубоватый оттенок?",
            options = listOf("Blue Parrot", "Black Parrot", "Apricot Parrot", "Estella Rijnveld"),
            correctAnswerIndex = 0,
            explanation = "Blue Parrot - тюльпан с необычным сиренево-голубоватым оттенком.",
            difficulty = "hard"
        ))

        // 🌷 ОБЩИЕ ВОПРОСЫ ПО ТЮЛЬПАНАМ
        insertQuestion(db, TestQuestion(
            id = 61,
            flowerTypeId = 4,
            question = "Какие тюльпаны цветут самыми первыми весной?",
            options = listOf("Ранние простые", "Махровые поздние", "Попугайные", "Дарвиновы гибриды"),
            correctAnswerIndex = 0,
            explanation = "Ранние простые тюльпаны зацветают самыми первыми, уже в начале весны.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 62,
            flowerTypeId = 4,
            question = "Какие тюльпаны имеют волнистые лепестки?",
            options = listOf("Попугайные", "Триумф", "Ранние простые", "Дарвиновы гибриды"),
            correctAnswerIndex = 0,
            explanation = "Попугайные тюльпаны отличаются волнистыми, часто асимметричными лепестками.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 63,
            flowerTypeId = 4,
            question = "Какие тюльпаны напоминают пионы?",
            options = listOf("Махровые поздние", "Ранние простые", "Триумф", "Попугайные"),
            correctAnswerIndex = 0,
            explanation = "Махровые поздние тюльпаны имеют пышные цветки, напоминающие пионы.",
            difficulty = "easy"
        ))

        insertQuestion(db, TestQuestion(
            id = 64,
            flowerTypeId = 4,
            question = "Какие тюльпаны самые высокие?",
            options = listOf("Дарвиновы гибриды", "Ранние простые", "Махровые ранние", "Триумф"),
            correctAnswerIndex = 0,
            explanation = "Дарвиновы гибриды могут достигать 60 см в высоту.",
            difficulty = "medium"
        ))

        insertQuestion(db, TestQuestion(
            id = 65,
            flowerTypeId = 4,
            question = "Какие тюльпаны лучше всего подходят для срезки?",
            options = listOf("Триумф", "Попугайные", "Ранние простые", "Махровые ранние"),
            correctAnswerIndex = 0,
            explanation = "Триумф тюльпаны имеют крупные бутоны и популярны для срезки.",
            difficulty = "medium"
        ))

        // 🌹 ВОПРОСЫ ДЛЯ РОЗ (FlowerTypeId = 1)

        // 🌸 Пионовидные розы (CategoryId = 1)
        insertQuestion(db, TestQuestion(
            id = 1,
            flowerTypeId = 1,
            flowerCategoryId = 1,
            question = "Какая роза известна как 'золотисто-абрикосовая' с пионовидной формой?",
            options = listOf("Juliet", "Keira", "Patience", "Avalanche"),
            correctAnswerIndex = 0,
            explanation = "Juliet - это золотисто-абрикосовая роза с пионовидной формой бутона и сильным фруктово-цветочным ароматом.",
            difficulty = "easy"
        ))

        // 🌹 Классические розы (CategoryId = 2)
        insertQuestion(db, TestQuestion(
            id = 6,
            flowerTypeId = 1,
            flowerCategoryId = 2,
            question = "Какая классическая роза идеально подходит для свадебных букетов?",
            options = listOf("Avalanche", "Freedom", "Red Naomi", "High & Magic"),
            correctAnswerIndex = 0,
            explanation = "Avalanche - чисто белая роза с крупными цветками, идеальная для свадебных композиций.",
            difficulty = "easy"
        ))

        // 🌿 Спрей-розы (CategoryId = 3)
        insertQuestion(db, TestQuestion(
            id = 11,
            flowerTypeId = 1,
            flowerCategoryId = 3,
            question = "Какая спрей-роза имеет мини-пионовидную форму?",
            options = listOf("Princess", "Mimi Eden", "Snowflake", "Majolica"),
            correctAnswerIndex = 0,
            explanation = "Princess - мини-пионовидная роза с нежно-розовыми аккуратными бутонами.",
            difficulty = "easy"
        ))

        // 💖 Романтические розы (CategoryId = 4)
        insertQuestion(db, TestQuestion(
            id = 14,
            flowerTypeId = 1,
            flowerCategoryId = 4,
            question = "Какая коллекция роз включает множество сортов с пионовидными формами?",
            options = listOf("David Austin Rose Collection", "Garden Spirit", "Wedding Spirit", "Romantic Antike"),
            correctAnswerIndex = 0,
            explanation = "David Austin Rose Collection - известная коллекция английских роз с пионовидными формами.",
            difficulty = "easy"
        ))

        // 🌺 Розы-камелии (CategoryId = 5)
        insertQuestion(db, TestQuestion(
            id = 17,
            flowerTypeId = 1,
            flowerCategoryId = 5,
            question = "Какая роза-камелия имеет светло-розовый цвет?",
            options = listOf("Pink Majolica", "Romantic Pink", "Garden Spirit", "Wedding Spirit"),
            correctAnswerIndex = 0,
            explanation = "Pink Majolica - светло-розовая роза с камелиевидной формой бутона.",
            difficulty = "medium"
        ))

        // 🌸 ВОПРОСЫ ДЛЯ ЛИЛИЙ (FlowerTypeId = 2)

        // 🌿 Азиатские гибриды (CategoryId = 6)
        insertQuestion(db, TestQuestion(
            id = 19,
            flowerTypeId = 2,
            flowerCategoryId = 6,
            question = "Какая азиатская лилия чисто белого цвета?",
            options = listOf("Navona", "Lollypop", "Matrix", "Landini"),
            correctAnswerIndex = 0,
            explanation = "Navona - чисто белая азиатская лилия с крупными цветками, устойчивая к непогоде.",
            difficulty = "easy"
        ))

        // 🌹 Восточные гибриды (CategoryId = 7)
        insertQuestion(db, TestQuestion(
            id = 23,
            flowerTypeId = 2,
            flowerCategoryId = 7,
            question = "Какая восточная лилия имеет ярко-розовый цвет с белой каймой?",
            options = listOf("Stargazer", "Casa Blanca", "Mona Lisa", "Acapulco"),
            correctAnswerIndex = 0,
            explanation = "Stargazer - знаменитая восточная лилия с ярко-розовым цветом, белой каймой и сильным ароматом.",
            difficulty = "easy"
        ))

        // 🎺 Трубчатые гибриды (CategoryId = 8)
        insertQuestion(db, TestQuestion(
            id = 27,
            flowerTypeId = 2,
            flowerCategoryId = 8,
            question = "Какая трубчатая лилия белого цвета с жёлтым центром?",
            options = listOf("Regale", "African Queen", "Golden Splendor", "Pink Perfection"),
            correctAnswerIndex = 0,
            explanation = "Regale - классическая трубчатая лилия белого цвета с жёлтым центром и ярким ароматом.",
            difficulty = "easy"
        ))

        // 🌼 LA-гибриды (CategoryId = 9)
        insertQuestion(db, TestQuestion(
            id = 29,
            flowerTypeId = 2,
            flowerCategoryId = 9,
            question = "Какая LA-гибрид лилия ярко-жёлтого цвета?",
            options = listOf("Royal Sun", "Ercolano", "Samur", "Donau"),
            correctAnswerIndex = 0,
            explanation = "Royal Sun - ярко-жёлтая LA-лилия с плотной формой бутона, хороша для срезки.",
            difficulty = "medium"
        ))

        // 💎 OT-гибриды (CategoryId = 10)
        insertQuestion(db, TestQuestion(
            id = 31,
            flowerTypeId = 2,
            flowerCategoryId = 10,
            question = "Какая OT-лилия может достигать 2,5 метров в высоту?",
            options = listOf("Scheherazade", "Conca d'Or", "Robina", "Silk Road"),
            correctAnswerIndex = 0,
            explanation = "Scheherazade - одна из высоких OT-лилий с бордово-жёлтым цветом и старинным стилем.",
            difficulty = "hard"
        ))

        // 🌿 Мартагон гибриды (CategoryId = 11)
        insertQuestion(db, TestQuestion(
            id = 33,
            flowerTypeId = 2,
            flowerCategoryId = 11,
            question = "Какая мартагон лилия теневынослива?",
            options = listOf("Album", "Claude Shride", "Russian Morning", "Arabian Night"),
            correctAnswerIndex = 0,
            explanation = "Album - чисто белая мартагон лилия, изящная и теневыносливая.",
            difficulty = "medium"
        ))

        // 🇺🇸 Американские гибриды (CategoryId = 12)
        insertQuestion(db, TestQuestion(
            id = 34,
            flowerTypeId = 2,
            flowerCategoryId = 12,
            question = "Какая американская лилия имеет красно-оранжевый цвет с вкраплениями?",
            options = listOf("Bellingham", "Afterglow", "Navona", "Stargazer"),
            correctAnswerIndex = 0,
            explanation = "Bellingham - экзотичная американская лилия красно-оранжевого цвета с точечными вкраплениями.",
            difficulty = "hard"
        ))

        // 🌼 ВОПРОСЫ ДЛЯ НАРЦИССОВ (FlowerTypeId = 3)

        // 🎺 Трубчатые нарциссы (CategoryId = 13)
        insertQuestion(db, TestQuestion(
            id = 35,
            flowerTypeId = 3,
            flowerCategoryId = 13,
            question = "Какой трубчатый нарцисс ярко-жёлтого цвета?",
            options = listOf("Dutch Master", "Golden Harvest", "Mount Hood", "Tahiti"),
            correctAnswerIndex = 0,
            explanation = "Dutch Master - классический ярко-жёлтый трубчатый нарцисс с ранним цветением.",
            difficulty = "easy"
        ))

        // 🌀 Цикламеновидные (CategoryId = 14)
        insertQuestion(db, TestQuestion(
            id = 37,
            flowerTypeId = 3,
            flowerCategoryId = 14,
            question = "Какой цикламеновидный нарцисс имеет очень раннее цветение?",
            options = listOf("February Gold", "Jetfire", "Peeping Tom", "Thalia"),
            correctAnswerIndex = 0,
            explanation = "February Gold - золотисто-жёлтый цикламеновидный нарцисс с очень ранним цветением.",
            difficulty = "medium"
        ))

        // 🌺 Махровые нарциссы (CategoryId = 15)
        insertQuestion(db, TestQuestion(
            id = 39,
            flowerTypeId = 3,
            flowerCategoryId = 15,
            question = "Какой махровый нарцисс имеет жёлтый цвет с оранжево-красной серединой?",
            options = listOf("Tahiti", "Cheerfulness", "Rip van Winkle", "Ice Follies"),
            correctAnswerIndex = 0,
            explanation = "Tahiti - пышный махровый нарцисс жёлтого цвета с оранжево-красной серединой.",
            difficulty = "medium"
        ))

        // 🥛 Крупночашечковые (CategoryId = 16)
        insertQuestion(db, TestQuestion(
            id = 41,
            flowerTypeId = 3,
            flowerCategoryId = 16,
            question = "Какой крупночашечковый нарцисс имеет белый цвет с розовой чашей?",
            options = listOf("Salome", "Carlton", "Ice Follies", "Pink Charm"),
            correctAnswerIndex = 0,
            explanation = "Salome - элегантный нарцисс с белоснежными лепестками и розово-лососевой чашей.",
            difficulty = "medium"
        ))

        // 🍶 Мелкочашечковые (CategoryId = 17)
        insertQuestion(db, TestQuestion(
            id = 43,
            flowerTypeId = 3,
            flowerCategoryId = 17,
            question = "Какой мелкочашечковый нарцисс имеет белый цвет с жёлтой чашей и красным ободком?",
            options = listOf("Actaea", "Barrett Browning", "Polar Ice", "Thalia"),
            correctAnswerIndex = 0,
            explanation = "Actaea - изящный нарцисс белого цвета с ярко-жёлтой чашей и красным ободком.",
            difficulty = "hard"
        ))

        // 🌟 Триандрус гибриды (CategoryId = 18)
        insertQuestion(db, TestQuestion(
            id = 44,
            flowerTypeId = 3,
            flowerCategoryId = 18,
            question = "Какой триандрус нарцисс чисто белого цвета?",
            options = listOf("Thalia", "Hawera", "Ice Wings", "Actaea"),
            correctAnswerIndex = 0,
            explanation = "Thalia - чисто белый триандрус нарцисс с несколькими цветками на стебле и сильным ароматом.",
            difficulty = "medium"
        ))
    }

    private fun insertQuestion(db: SQLiteDatabase, question: TestQuestion) {
        val values = ContentValues().apply {
            put(COLUMN_ID, question.id)
            put(COLUMN_FLOWER_TYPE_ID, question.flowerTypeId)
            put(COLUMN_FLOWER_CATEGORY_ID, question.flowerCategoryId ?: 0)
            put(COLUMN_QUESTION, question.question)
            put(COLUMN_OPTIONS, question.options.joinToString("|||"))
            put(COLUMN_CORRECT_ANSWER_INDEX, question.correctAnswerIndex)
            put(COLUMN_EXPLANATION, question.explanation)
            put(COLUMN_DIFFICULTY, question.difficulty)
        }
        db.insert(TABLE_QUESTIONS, null, values)
    }

    fun getQuestionsByFlowerType(flowerTypeId: Int): List<TestQuestion> {
        return getQuestions("$COLUMN_FLOWER_TYPE_ID = ?", arrayOf(flowerTypeId.toString()))
    }

    fun getQuestionsByCategory(categoryId: Int): List<TestQuestion> {
        return getQuestions("$COLUMN_FLOWER_CATEGORY_ID = ?", arrayOf(categoryId.toString()))
    }

    fun getAllQuestions(): List<TestQuestion> {
        return getQuestions(null, null)
    }

    private fun getQuestions(selection: String?, selectionArgs: Array<String>?): List<TestQuestion> {
        val questions = mutableListOf<TestQuestion>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_QUESTIONS,
            null,
            selection,
            selectionArgs,
            null, null, "${COLUMN_ID} ASC"
        )

        while (cursor.moveToNext()) {
            val question = TestQuestion(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                flowerTypeId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FLOWER_TYPE_ID)),
                flowerCategoryId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FLOWER_CATEGORY_ID)).takeIf { it > 0 },
                flowerVarietyId = null,
                question = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_QUESTION)),
                options = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPTIONS)).split("|||"),
                correctAnswerIndex = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CORRECT_ANSWER_INDEX)),
                explanation = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EXPLANATION)),
                difficulty = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY))
            )
            questions.add(question)
        }
        cursor.close()
        return questions
    }
}