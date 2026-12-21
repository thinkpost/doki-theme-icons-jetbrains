plugins {
  `kotlin-dsl`
}

repositories {
  mavenLocal()
  mavenCentral()
  maven {
    name = "GitHubPackages"
    url = uri("https://maven.pkg.github.com/doki-theme/doki-build-source-jvm")
    credentials {
      username = System.getenv("GITHUB_ACTOR")
      password = System.getenv("GITHUB_TOKEN")
    }
  }
}

dependencies {
  implementation("org.apache.groovy:groovy-xml:4.0.33")
  implementation("org.jsoup:jsoup:1.15.4")
  implementation("io.unthrottled.doki.build.jvm:doki-build-source-jvm:88.0.5")
}
