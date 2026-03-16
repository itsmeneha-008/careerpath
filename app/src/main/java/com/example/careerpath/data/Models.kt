package com.example.careerpath.data

enum class Branch(val displayName: String) {
    CSE("Computer Science"),
    ECE("Electronics"),
    ME("Mechanical"),
    EEE("Electrical"),
    AIML("AI & Machine Learning")
}

enum class Year(val displayName: String) {
    FIRST("1st Year"),
    SECOND("2nd Year"),
    THIRD("3rd Year"),
    FOURTH("4th Year")
}

data class Channel(val name: String, val url: String)
data class Skill(val name: String, val channels: List<Channel>)
data class RoadmapItem(val year: Year, val skills: List<Skill>)

data class BranchRoadmap(
    val id: Branch,
    val name: String,
    val icon: String, // Resource ID for icons
    val color: Long, // Hex color
    val roadmaps: List<RoadmapItem>
)

data class UserProfile(
    val name: String,
    val email: String,
    val branch: Branch? = null,
    val year: Year? = null
)