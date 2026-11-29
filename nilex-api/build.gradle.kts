dependencies {
    implementation(libs.lettuce)
    implementation(libs.hikari)
    implementation(libs.flyway.core)
    implementation(libs.flyway.database.postgresql)
    implementation(libs.coroutines.core)
    implementation(libs.slf4j.api)
    runtimeOnly(libs.postgresql)
}
