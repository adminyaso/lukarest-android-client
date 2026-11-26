package com.lukasoft.lukarest.ui.components

fun requestTypeLabel(type: String): String = when (type) {
    "ShiftHourChange" -> "Vardiya saati değişikliği"
    "WeeklyOffDayChange" -> "Haftalık izin değişimi"
    "AnnualLeave" -> "Yıllık izin talebi"
    "ExcusedLeave" -> "Mazeret izni"
    "StockDepletion" -> "Stok bitti"
    "EquipmentFault" -> "Arıza"
    "GeneralNeed" -> "İhtiyaç"
    else -> "Talep"
}

fun requestStatusLabel(status: String): String = when (status.lowercase()) {
    "pending" -> "Beklemede"
    "approved" -> "Onaylandı"
    "rejected" -> "Reddedildi"
    "cancelled" -> "İptal edildi"
    else -> "Talep"
}
