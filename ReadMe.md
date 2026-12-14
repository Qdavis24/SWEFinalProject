### Quick Start:
- FROM CLONE:
  - run git clone <url> from the directory you want to clone the project into
  - open FinalProject in intellij
  - open project structure
  - go to modules
  - add the below three modules

  ![img.png](src/ReadMeResources/img.png)
  - go to testing package
  - add junit to class path by hovering over the import (intellij should give you a prompt to add it)
  - run Main.java



- FROM ZIP
  - extract the zip in a directory of your choice
  - open FinalProject in intellij
  - run Main.java
  - instructions for use below (these instructions rely on a database that is included only in the zip not repo)
  - if you encounter errors due to missing modules follow the clone instructions to add the dependencies

#### login as admin (preseeded)
- username: admin
- password: admin
- click login button

#### create account
- set your username and password
- click create button

#### login
- set your username and password
- click login button

#### Admin Facing
- Swap between the two screens by using the nav bar
    - equipment (equipment CRUD)
    - transactions (view all transactions recorded)


#### Customer Facing
- Swap between the two screens using the nav bar
  - checkout (checkout equipment)
  - return (return equipment)
  - view transaction (see your own transaction history)


### UML
- the UML focuses on only the most important parts of the architecture to avoid bloat and increasing the
- difficulty to read the UML
- Properties and Methods have been compressed to only essential ones to know how a component works
[UML.pdf](../UML.pdf)
![img_1.png](src/ReadMeResources/img_1.png)


### User Stories (student referes to user of the app (student, or faculty))
- As an administrator I want to add new equipment with a name and quantity so students and faculty can borrow it.
- As an administrator I want to be able to update equipment as details change so I can provide customers with an accurate log
- As an administrator I want to be able to delete equipment so I can keep our logs accurate
- As an administartor I want to see all our equipment so I can easily check what we have in stock
- As a student I want to see all the available equipment so I can see what I can check out quickly
- As a student I want to be able to check out equipment so that I can get access to what I need
- As a student I want to be able to return equipment so that I can give back the equipment I needed
- As an administrator I want equipment checkouts to be recorded (transactions) with their borrower, checkout date, expected return date, and true return date so I can keep track of who is borrowing equipment and use date related details to help with scheduling staff.
- As an administrator I want to see all the records of equipment rentals so I can easily get a look at demand
- As a student I want to see my own personal rental history (transactions) so that I can see what I have used in the past
- As an administrator I want to prevent checking out of unavailable equipment so that I don't have to deal with angry customers
- As an admininstrator I want all equipment, accounts, and checkouts to persist permenently between app sessions so that I can keep records more effectively
- As a student I want to create an account so I can start borrowing equipment without having to ask and administrator
- As a student I want to login securely so that other customers cannot access my equipment rental data
- As a student I want to logout securely so that other customers cannot access my equipment rental data
- As an administrator I want to prevent non admins from accessing administrator functionality like creating, editing, and updating equipment.
- As a student I want to be taken to the customer dashboard when I log in so that I only see the features meant for me
- As an administrator I want all equipments, accounts, and checkouts to prevent invalid data from being entered
- As a student I want clear error messages so I can understand what went wrong during attempted actions
- As an administrator I want clear error messages so I can understand what went wrong during attempted actions


### Documentation used:
- Date Picker: https://www.tutorialspoint.com/article/how-to-create-a-date-spinner-in-java
- Spinners: https://docs.oracle.com/javase/tutorial/uiswing/components/spinner.html
- Grid Layout: https://docs.oracle.com/javase/tutorial/uiswing/layout/grid.html, https://stackoverflow.com/questions/6072956/how-to-correct-center-gridlayout-using-standard-java-layout-managers/6076340#6076340
- Box Layout: https://docs.oracle.com/javase/tutorial/uiswing/layout/box.html
- How to get source of action listener event: https://stackoverflow.com/questions/28096722/getting-source-of-an-event-in-java
- Logging (didn't get to this): https://stackoverflow.com/questions/15758685/how-to-write-logs-in-text-file-when-using-java-util-logging-logger, https://commons.apache.org/proper/commons-logging/apidocs/org/apache/commons/logging/LogFactory.html