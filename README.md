# Hi, I'm Alexander! 👋

This project is an automation framework for running automated tests of web pages using Serenity BDD 4.0
## Architecture
```bash
my-serenity-project
├── src
│   ├── test
│   │   ├── java             # Step Definitions
│   │   └── resources
│   │       └── features     # Gherkin .feature files
├── pom.xml                  # Maven configuration
└── serenity.conf            # Serenity configuration
```

## Features

The following features are automated in the framework
- Home page
- Product Detail Page
- Purchase Product Page

## Installation

Tools
- [IntelliJ IDEA](https://www.jetbrains.com/idea/download/)
- [Choco](https://chocolatey.org/install)

IntelliJ Plugins
- [Cucumber](https://plugins.jetbrains.com/plugin/7212-cucumber-for-java)
- [Gherkin](https://plugins.jetbrains.com/plugin/9164-gherkin)

Project
```bash
  choco install git -y
  choco install maven
  choco install openjdk
  mvn clean install
```

## Deployment

To deploy this project execute starter/CucumberTestSuite.java file 

You can also use the follow command in the console:

```bash
  mvn verify
```
## Results
![evidences](report.png)

## Authors

- [@AlexanderGiovanni](https://github.com/AlexanderGamarra)


## Support

For support, email agamarrat@outlook.com