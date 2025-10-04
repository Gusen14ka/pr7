plugins {
    application
    java
}

group = "com.task7"
version = "1.0"

repositories {
    mavenCentral()
}


sourceSets {
    getByName("main").java.srcDirs("src")
}


application {
    mainClass.set("com.Main")
}
