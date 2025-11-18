# Preconditions

1. Java 17
2. Docker Desktop
3. Gradle 7.5.1
4. Empfohlen

# IntelliJ-Einstellungen (File -> Settings)

## Build, Execution, Deployment

    -> Build Tools
        -> Gradle 
            -> Run tests using -> IntelliJ IDEA
            -> Distribution -> Wrapper
    -> Compiler
        -> Annotation Processor
            -> Enable annotation processing

## Plugins

    -> Install Lombok

# Project Settings (File -> Project Structure...)

## Project

    -> SDK Java 17

# Start the build

## Gradle

    -> Tasks -> build -> bootJar
