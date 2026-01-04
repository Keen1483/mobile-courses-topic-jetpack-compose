package com.dongmo.coursetopic.data

import com.dongmo.coursetopic.R
import com.dongmo.coursetopic.model.Topic

class Datasource {
    fun loadTopics(): List<Topic> {
        return listOf<Topic>(
            Topic(R.drawable.architecture, R.string.architecture, R.string.architecture_topics),
            Topic(R.drawable.automotive, R.string.automotive, R.string.automotive_topics),
            Topic(R.drawable.biology, R.string.biology, R.string.biology_topics),
            Topic(R.drawable.business, R.string.business, R.string.business_topics),
            Topic(R.drawable.crafts, R.string.crafts, R.string.crafts_topics),
            Topic(R.drawable.culinary, R.string.culinary, R.string.culinary_topics),
            Topic(R.drawable.design, R.string.design, R.string.design_topics),
            Topic(R.drawable.drawing, R.string.drawing, R.string.drawing_topics),
            Topic(R.drawable.ecology, R.string.ecology, R.string.ecology_topics),
            Topic(R.drawable.engineering, R.string.engineering, R.string.engineering_topics),
            Topic(R.drawable.fashion, R.string.fashion, R.string.fashion_topics),
            Topic(R.drawable.film, R.string.film, R.string.film_topics),
            Topic(R.drawable.finance, R.string.finance, R.string.finance_topics),
            Topic(R.drawable.gaming, R.string.gaming, R.string.gaming_topics),
            Topic(R.drawable.geology, R.string.geology, R.string.geology_topics),
            Topic(R.drawable.history, R.string.history, R.string.history_topics),
            Topic(R.drawable.journalism, R.string.journalism, R.string.journalism_topics),
            Topic(R.drawable.law, R.string.law, R.string.law_topics),
            Topic(R.drawable.lifestyle, R.string.lifestyle, R.string.lifestyle_topics),
            Topic(R.drawable.music, R.string.music, R.string.music_topics),
            Topic(R.drawable.painting, R.string.painting, R.string.painting_topics),
            Topic(R.drawable.photography, R.string.photography, R.string.photography_topics),
            Topic(R.drawable.physics, R.string.physics, R.string.physics_topics),
            Topic(R.drawable.tech, R.string.tech, R.string.tech_topics)
        )
    }
}