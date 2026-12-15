plugins {
    id("java")
    application
}

group = "sk.plaut"
version = "1.0-SNAPSHOT"

val tambouiVersion = "0.7.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // PicoCLI integrácia: použitie TamboUI v existujúcom PicoCLI príkaze
    //implementation("dev.tamboui:tamboui-picocli:${tambouiVersion}")
    // Toolkit DSL: deklaratívne API s komponentmi, focus managerom atď.
    implementation("dev.tamboui:tamboui-toolkit:${tambouiVersion}")
    // Terminálový backend nad Panama (FFM) pre moderné JDK (21+)
    implementation("dev.tamboui:tamboui-panama-backend:${tambouiVersion}")
    // Renderovanie Markdownu (CommonMark + GFM)
    implementation("dev.tamboui:tamboui-markdown:${tambouiVersion}")
    // Toolkit element, ktorý obaľuje Markdown renderer pre DSL
    implementation("dev.tamboui:tamboui-toolkit-markdown:${tambouiVersion}")
}

application {
    //mainClass = "sk.pitowka.tamboui.Main"
    mainClass = "sk.pitowka.tamboui.SandBox"
}

tasks.test {
    useJUnitPlatform()
}