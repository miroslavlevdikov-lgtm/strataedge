package gbcorp.c16.strataedge.com.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import gbcorp.c16.strataedge.com.domain.model.STRG

@Entity(tableName = "tv_bookings")
data class STRGEntity(
    @PrimaryKey
    val id: String,
    val bookingNumber: String,
    val fullName: String,
    val phone: String,
    val email: String,
    val companyName: String?,
    val serviceTitle: String,
    val format: String,
    val date: String,
    val time: String,
    val addressNote: String?,
    val comment: String?,
    val createdAt: Long,
    val status: String
)

fun STRGEntity.toDomainModel(): STRG {
    return STRG(
        id = id,
        bookingNumber = bookingNumber,
        fullName = fullName,
        phone = phone,
        email = email,
        companyName = companyName,
        serviceTitle = serviceTitle,
        format = format,
        date = date,
        time = time,
        addressNote = addressNote,
        comment = comment,
        createdAt = createdAt,
        status = status
    )
}

fun STRG.toEntity(): STRGEntity {
    return STRGEntity(
        id = id,
        bookingNumber = bookingNumber,
        fullName = fullName,
        phone = phone,
        email = email,
        companyName = companyName,
        serviceTitle = serviceTitle,
        format = format,
        date = date,
        time = time,
        addressNote = addressNote,
        comment = comment,
        createdAt = createdAt,
        status = status
    )
}
