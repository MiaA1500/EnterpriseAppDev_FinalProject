This program is used to add, delete, and keep track of students in a central digital location.

# Problem Statement
Physical records can be hard to keep track of and retrieve. A “digital filing cabinet” allows all of the records to be stored collected in a central and easily accessible location. 
Instead of faculty thumbing through large filing cabinets, they would simply enter a student’s name, saving countless hours. The UC student directory should create a central location
for faculty and student alike to create, view, delete, and manage student records according to their need. 

# Set-up

In MySQL run the 'enterpriseappdev_finalproject.sql' script in your MySQL manager in the database of your choice. In src/main/resources/application.properties, change the 
spring.datasource.username and spring.datasource.password to the password of your local MySQL instance, as well as setting the url to your local instance.

The program should now build and run as long as your database is running and accessible. 

# Using the program. 

On first visit, you will need to enter the credentials to access the program. These are located in the application.properties.

Once logged in, the student table will be shown, as well as buttons to add a student. Once a student is added, it will be added to the Database, and shown on the table.
Once on the table you can update the student's information or delete the student.
