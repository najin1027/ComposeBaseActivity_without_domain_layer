package com.example.base.core.data.soruce.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Room Database의 메인 클래스.
 * 앱의 모든 Entity와 Dao를 이곳에 등록해야 합니다.
 */


//@Database(
//    entities = [HomeEntity::class, SettingsEntity::class],
//    version = 1, // DB 스키마가 변경될 때마다 버전을 올려야 합니다.
//    exportSchema = false // 스키마 파일 export 여부. 특별한 목적이 없다면 false로 둡니다.
//)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun homeDao(): HomeDao
//    abstract fun settingsDao(): SettingsDao
//
//}