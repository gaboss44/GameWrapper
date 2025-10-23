
group = "com.github.gaboss44"
version = rootProject.version

subprojects {
    dependencies {
        compileOnly(project(":api"))
    }
}