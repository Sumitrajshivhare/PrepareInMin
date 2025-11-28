package com.sumsumsumit.prepareinmin.data

import com.sumsumsumit.prepareinmin.model.FlashCard

object MockRepository {
    fun getCardsByTopic(topic: String): List<FlashCard> {
        return when (topic.lowercase()) {
            "java" -> listOf(
                FlashCard("What is JVM?", "Java Virtual Machine — runs Java bytecode."),
                FlashCard("What is JDK?", "Java Development Kit — tools + libraries to develop Java apps."),
                FlashCard("What is OOP?", "Object-Oriented Programming — encapsulation, inheritance, polymorphism.")
            )
            "spring boot" -> listOf(
                FlashCard("What is Spring Boot?", "Framework for building microservices with minimal setup."),
                FlashCard("What is @RestController?", "Combines @Controller and @ResponseBody annotations."),
                FlashCard("What is Dependency Injection?", "Spring’s way to manage object creation and wiring.")
            )
            else -> listOf(
                FlashCard("Welcome!", "Start a new 3-minute learning burst in PrepareInMin.")
            )
        }
    }
}
