package org.sopt.official.mds.foundation.base.annotation

@RequiresOptIn(
    message = "베이스 컬러 토큰보다 시멘틱 컬러 토큰 사용을 권장합니다. 대응하는 시멘틱 토큰이 없는 경우에만 베이스 컬러 토큰을 사용해 주세요.",
    level = RequiresOptIn.Level.WARNING,
)
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.PROPERTY)
annotation class BaseColorToken