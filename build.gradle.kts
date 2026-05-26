plugins {
    id("application")
    id("org.openjfx.javafxplugin") version "0.1.0" //para descargar e instalar JavaFx
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

application{
    mainClass="daw.tema8.Ejemplo1" //<<de donde va a partir la ejecución
}

javafx{
    modules("javafx.controls","javafx.fxml") //módulos de JavaFx que vamos a necesitar. El primero los componentes para los formularios. El segundo es para scenebuilder
    version="21"
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}
