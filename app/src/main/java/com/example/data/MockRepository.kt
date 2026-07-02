package com.example.data

import java.util.UUID

data class User(
    val id: String,
    val name: String,
    val phone: String,
    val role: String,
    val approved: Boolean
)

data class Event(
    val id: String,
    val title: String,
    val description: String,
    val date: String,
    val time: String,
    val location: String,
    val locationLink: String = "",
    val eventImageUrl: String = "",
    val capacity: Int,
    val currentParticipantsCount: Int = 0,
    val isPaid: Boolean,
    val price: Long,
    val status: String, // active, full, cancelled
    val createdBy: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class Request(
    val id: String,
    val userName: String,
    val eventTitle: String,
    val amount: Long,
    val status: String // pending, approved, rejected
)

data class AdminAccount(
    val id: String,
    val phoneNumber: String = "",
    val password: String = "", // TODO: For production, do not store plain passwords. Use a secure backend.
    val role: String, // "admin" or "creator"
    val displayName: String = "",
    val profileImageUrl: String = "",
    val bio: String = "",
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

class MockRepository {
    private val _users = mutableListOf(
        User("1", "آرش", "09120000001", "کاربر", true),
        User("2", "سارا", "09120000002", "کاربر", true),
        User("3", "نیما", "09120000003", "کاربر", false)
    )

    private val _events = mutableListOf(
        Event("1", "پارتی جمعه", "یه دورهمی عالی", "۱۴۰۳/۰۵/۱۲", "۲۲:۰۰", "تهران، ولنجک", "", "", 50, 18, true, 500000, "active", "creator_1"),
        Event("2", "کافه گپ", "گپ و گفت صمیمی", "۱۴۰۳/۰۵/۱۵", "۱۸:۰۰", "کافه امیر", "", "", 20, 5, false, 0, "active", "creator_1")
    )

    private val _requests = mutableListOf(
        Request("1", "علی", "پارتی جمعه", 500000, "pending"),
        Request("2", "مریم", "پارتی جمعه", 500000, "pending")
    )

    // For MVP, we use hardcoded credentials as sample data.
    // For production, use secure backend authentication.
    private val _admins = mutableListOf(
        AdminAccount("admin_1", "09121111111", "admin123", "admin", "ادمین تست", "", "من یه ادمینم"),
        AdminAccount("creator_1", "", "abbasi8120", "creator", "سازنده اصلی", "", "بنیان‌گذار ۱۴۳۲")
    )

    var currentUser: AdminAccount? = null

    fun loginCreator(password: String): Boolean {
        val creator = _admins.find { it.role == "creator" && it.password == password }
        if (creator != null) {
            currentUser = creator
            return true
        }
        return false
    }

    fun loginAdmin(phone: String, password: String): Boolean {
        val admin = _admins.find { it.role == "admin" && it.phoneNumber == phone && it.password == password }
        if (admin != null) {
            currentUser = admin
            return true
        }
        return false
    }

    fun updateProfile(displayName: String, bio: String, profileImageUrl: String) {
        currentUser = currentUser?.copy(
            displayName = displayName,
            bio = bio,
            profileImageUrl = profileImageUrl,
            updatedAt = System.currentTimeMillis()
        )
        // update in list too
        currentUser?.let { updated ->
            val index = _admins.indexOfFirst { it.id == updated.id }
            if (index != -1) {
                _admins[index] = updated
            }
        }
    }

    fun getUsers() = _users.toList()
    fun getEvents() = _events.toList()
    fun getRequests() = _requests.toList()

    fun addEvent(event: Event) {
        _events.add(event)
    }

    fun deleteEvent(id: String) {
        _events.removeAll { it.id == id }
    }

    fun approveRequest(id: String) {
        val index = _requests.indexOfFirst { it.id == id }
        if (index != -1) {
            _requests[index] = _requests[index].copy(status = "approved")
        }
    }

    fun rejectRequest(id: String) {
        val index = _requests.indexOfFirst { it.id == id }
        if (index != -1) {
            _requests[index] = _requests[index].copy(status = "rejected")
        }
    }
}
