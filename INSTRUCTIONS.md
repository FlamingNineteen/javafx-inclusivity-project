# Final Project: Designing Socially Inclusive Systems Using Java and JavaFX
In this project, you will design and develop a **Java desktop application with a JavaFX graphical user interface (GUI)** that addresses a real-world problem or promotes social inclusion, accessibility, equity, or community support.

The purpose of this project is to apply the advanced Java programming concepts covered throughout the course while designing a functional and user-friendly application.

Your project should demonstrate your understanding of **object-oriented programming, inheritance, polymorphism, interfaces, abstract classes, collections, event handling, and JavaFX GUI development.**

Possible themes include:
- Support networks for BIPOC communities.
- Women's mentorship and career development platforms.
- Resource hubs for LGBTQ+ individuals.
- Accessibility-focused services for people with disabilities.
- Community resource management systems.
- Educational and financial assistance tools for underserved communities.
- You may select one of these topics or propose another socially relevant idea.
- Your application should solve a meaningful problem, provide useful functionality, and demonstrate the programming skills developed in CS 143.

**Important:** Your project must be a working Java application with a JavaFX graphical user interface. A console-only application will not satisfy the project requirements.

## Team Formation
You will work in teams of two students to design, implement, test, and present your application.
#### Choose Your Partner
Find a classmate with similar project interests. Once you have selected your partner, enter both names in the designated Project Group Sign-Up Sheet.
#### Need Assistance Finding a Partner?
If you are unable to find a partner, add your name under "Students without groups" in the same Google Sheet and notify me. Each team member is expected to contribute meaningfully to project design, implementation, testing, documentation, and presentation.

## Required Java Programming Concepts
Your project must demonstrate the following concepts covered in CS 143.
1. **Object-Oriented Programming**
    - Create multiple classes with clearly defined responsibilities.
    - Demonstrate encapsulation using private fields, constructors, getters, and setters where appropriate.
    - Use objects to represent meaningful entities in your application.
    - Organize code into logical classes and packages.
2. **Inheritance and Polymorphism**
    - Implement at least one meaningful inheritance relationship.
    - Demonstrate method overriding.
    - Use polymorphism to manage different object types or behaviors.
        - For example, a community resource management application could have a `Resource` superclass with `ScholarshipResource`, `CareerResource`, and `HealthResource` subclasses.
3. **Interfaces or Abstract Classes**
    - Implement at least one interface or abstract class.
    - Define shared behaviors or requirements using abstract methods or interface methods.
    - Demonstrate how different classes implement these behaviors.
4. **Collections and Generics**
    - Use at least one Java collection, such as `ArrayList` or `HashMap`, to manage application data.
    - Use generics appropriately.
    - Demonstrate adding, searching, filtering, updating, or removing items from collections.
        - For example, `ArrayList<Resource>` to store available resources and `HashMap<Integer, User>` to organize users by ID.
5. **Lambda Expressions and Event Handling**
    - Use JavaFX event handlers to respond to user interactions.
    - Include at least one lambda expression.
    - Demonstrate event-driven programming through buttons, selections, forms, or other GUI controls.
6. **Additional Advanced Java Concepts**
    - Implement at least one additional concept from the following:
        - Recursion
        - Exception handling and input validation
        - Additional uses of interfaces or functional interfaces
        - Nested or anonymous classes
        - More advanced collection operations or algorithms
    - Select a concept that makes sense for your application's functionality rather than adding unnecessary code.
## Mandatory JavaFX Graphical User Interface
Your project must include a fully functional GUI developed using JavaFX.
- A program that only uses console input and output is not acceptable.
- Your JavaFX interface must include:
    1. **Main Application Window:** A JavaFX stage and scene displaying your application.
    2. **Navigation:** A way for users to navigate between different features, views, or sections.
    3. **User Input:** Appropriate controls such as TextField, ComboBox, CheckBox, DatePicker, or TextArea.
    4. **Interactive Controls:** Buttons or other controls that trigger meaningful actions.
    5. **Output Display:** Display results using JavaFX components such as Label, ListView, TableView, or TextArea.
    6. **Input Validation:** Handle invalid or missing inputs appropriately and display understandable error messages.
    7. **User-Friendly Design:** Organize your interface logically with readable labels and consistent formatting.
- You may use JavaFX layout components such as VBox, HBox, BorderPane, and GridPane.
- Using Scene Builder and FXML is optional. You may create your interface entirely through Java code.

**Important:** The JavaFX interface must be connected to your actual application logic. A GUI containing nonfunctional buttons or static screens will not satisfy the requirements.

## Database Requirements
**No database is required for this project.** You do not need to install, configure, or connect to MySQL, SQLite, MongoDB, or any other database.

Instead, you may store and manage application data using Java collections, such as:
- `ArrayList`
- `HashMap`
- Other appropriate Java collection classes

Your application may use sample data, hardcoded initial records, or data entered by users during program execution.
- It is acceptable for your application's data to reset when the program closes.
- File-based storage is optional, but not required.

**Your focus should be on demonstrating Java programming skills, object-oriented design, application functionality, and JavaFX GUI development rather than database connectivity.**

## Project Features and Functionality
Your application must implement at least five distinct, working features relevant to your selected theme. Possible features include:
1. **Add Information:** Allow users to register, create entries, or add resources.
2. **View Information:** Display available resources, user records, or other relevant information.
3. **Search or Filter:** Allow users to search for information based on a name, category, eligibility, or other criteria.
4. **Update or Remove:** Allow users to modify or remove information stored in the application.
5. **Calculations or Analysis:** Implement a calculation or analysis feature relevant to your application.

These are examples, not a required feature list. Teams may design different features appropriate to their projects.

#### Calculation Requirement
Your project must include at least one meaningful calculation or data-processing feature. The calculation must use actual input or application data and display results through the JavaFX interface. Examples include:
- Scholarship or financial aid eligibility calculator.
- Donation tracking and total contribution calculator.
- Community program budget calculator.
- Fair wage comparison tool.
- Resource usage statistics.
- Volunteer hours tracker.
- Percentage-based progress or eligibility calculations.

## Coding and Design Requirements
Your application must follow proper Java programming and object-oriented design practices.
#### Code Organization
- Use multiple Java classes rather than placing the entire application inside one class.
- Separate GUI-related code from business logic wherever practical.
- Organize related classes into appropriate packages.
- Use meaningful class, method, and variable names.
- Demonstrate good use of constructors, access modifiers, and methods.
- Avoid unnecessary duplication of code.
#### Documentation
- Include comments explaining important classes, methods, and complex logic.
- Follow consistent formatting and indentation.
- Include a `README` file explaining how to run your application.
#### UML Class Diagram
- Create a UML class diagram showing the major classes in your application and their relationships. Your diagram should identify:
    - Major classes and their responsibilities.
    - Important attributes and methods.
    - Inheritance relationships.
    - Interfaces or abstract classes.
    - Other important class relationships.
- You may use any UML diagramming tool or create a neatly organized diagram yourself.
#### Testing
- Test the major functionalities of your application.
- Include test cases for normal user interactions, invalid inputs, and important calculations.
    - JUnit testing is encouraged, particularly for calculation methods and application logic that can be tested independently of the JavaFX interface.
## Project Submission Requirements
Your project consists of three separate submissions.

### Submission 1: Project Presentation – 100 Points
**Due: November 29, 2026**

Prepare a presentation explaining your project, its design, and the Java concepts you implemented. Your presentation should include:
1. **Project Overview:** Introduce your application, its purpose, and target audience.
2. **Social Inclusion Focus:** Explain the social issue or community need addressed by your project.
3. **Features and Functionality:** Describe at least five implemented or planned features.
4. **Java Concepts:** Explain how inheritance, polymorphism, interfaces or abstract classes, and collections are used in your application.
5. **JavaFX Interface:** Show screenshots, prototypes, or a live demonstration of your graphical interface.
6. **UML Class Diagram:** Explain the major classes and relationships.
7. **Implementation Strategy:** Describe how your team organized and developed the application.

Both team members must participate in the presentation. If some features are still under development, explain your implementation plan and what remains to be completed.

### Submission 2: Java Project Code – 200 Points
**Due: December 9, 2026**

Submit your complete Java project as a ZIP file. Your submission must contain:
- All Java source files (.java).
- JavaFX application code and controller classes, if applicable.
- FXML files, if used.
- Required project resources, such as images or CSS files.
- A `README` file with clear instructions to run the application.
- Sample data files, if your project uses them.

Your submitted project must be complete and functional.
- The application must launch successfully.
- All five required features must work.
- JavaFX must be used for the GUI.
- Required advanced Java concepts must be demonstrated.
- No database connection is necessary.
- The project should be submitted in a form that can be opened and run in Eclipse or another standard Java IDE with the required JavaFX setup.

### Submission 3: Written Project Report - 100 Points
**Due: December 9, 2026**

Submit a written report documenting your application, its design, implementation, and testing. Your report should include the following sections:
1. **Project Overview:** Describe the project topic, purpose, target audience, and real-world relevance.
2. **Features and Functionality:** Explain each of the five required features, including how users interact with them.
3. **Object-Oriented Design:** Explain the Java classes used in your project and demonstrate your use of inheritance, polymorphism, encapsulation, and interfaces or abstract classes.
4. **UML Class Diagram:** Include your UML class diagram and explain the relationships between important classes.
5. **JavaFX GUI Design:** Include screenshots of your application and explain how the user interface works.
6. **Implementation and Algorithms:** Describe your implementation approach, including important algorithms, collection usage, event handling, and calculations.
7. **Testing:** Provide test cases showing how you tested the application's major features. For each test case, include the input or action, expected result, and actual result.
8. **Results and Challenges:** Discuss the outcomes of your project, any challenges encountered, and how your team resolved them.
9. **`README` / Execution Instructions:** Explain the steps needed to open and execute your application, including JavaFX configuration and other dependencies.
10. **Team Contributions:** Briefly describe each team member's responsibilities and contributions.

## Suggested Project Ideas
The following projects are examples to help you get started. You are welcome to create your own application based on an approved socially relevant theme.

| Project Idea | Possible Features
| - | -
| Community Resource Management System | Add, view, search, filter, and organize community resources
| Women in STEM Mentorship Platform | Manage mentors, students, mentorship requests, and available programs
| Scholarship Eligibility System | Track scholarships, manage student profiles, and calculate eligibility
| LGBTQ+ Community Support Hub | Organize support services, events, and community resources
| Accessible Hospital Management System | Manage patients, appointments, accessibility needs, and available services
| Fair Wage Calculator | Compare wages, calculate pay differences, and display results
| Inclusive Banking Management System | Manage simulated accounts, transactions, balances, and financial assistance programs
| Volunteer Management System | Register volunteers, track hours, assign activities, and calculate contributions
| Cultural Events and Awareness Calendar | Add, search, organize, and display cultural celebrations and community events
| Social Justice Donation Tracker | Record contributions, organize causes, calculate totals, and display donation summaries
| Inclusive Student Support System | Manage academic support resources, tutoring opportunities, and student assistance programs
| Multilingual Community Resource Organizer | Categorize resources, support different language preferences, and provide accessible navigation

These examples are intended to inspire your project. You do not need to implement every feature listed for a particular idea.

## Evaluation Criteria
Your project will be evaluated using the following grading breakdown.

### Presentation (100 Points)
| Component | Points
| - | -
| Project overview and social relevance | 20 points
Features and functionality explanation | 25 points
Java concepts and UML diagram | 25 points
JavaFX interface demonstration or design | 20 points
Organization and team participation | 10 points

### Java Project Code (200 Points)
| Component | Points
| - | -
| JavaFX GUI design and functionality | 50 points
| Five required application features | 50 points
| Object-oriented design, inheritance, and polymorphism | 35 points
| Interfaces or abstract classes, collections, generics, and event handling | 35 points
| Additional advanced Java concept and calculation requirement | 20 points
Code organization, readability, and documentation | 10 points

### Written Report (100 Points)
| Component | Points
| - | -
| Project overview and feature descriptions | 20 points
| OOP design and UML class diagram | 25 points
| JavaFX interface documentation and screenshots | 15 points
| Algorithms and implementation explanation | 15 points
| Testing and results | 15 points
| `README` and team contributions | 10 points

### Total
| Component | Points
| - | -
| Project Presentation | 100
| Java Project Code and Functionality | 200
| Written Project Report | 100
| **Total** | **400**

## Important Reminders
- **JavaFX GUI is mandatory.** Console-only programs will not be accepted.
- **No database is required.** Java collections and in-memory data are sufficient.
- Your project must demonstrate advanced Java programming concepts.
- Your project must include at least five functional features and one meaningful calculation.
- Multiple classes and proper object-oriented design are expected.
- Both team members are expected to contribute.
- Make sure your submitted application runs successfully.
- Submit all three project components by their respective deadlines.
#### Final Submission Deadlines
- **November 29, 2026:** Project Presentation (100 points)
- **December 9, 2026:** Java Project Code (200 points)
- **December 9, 2026:** Written Project Report (100 points)

The goal is to develop a meaningful, functional Java application that combines technical programming skills with thoughtful application design and real-world relevance.
