<p><a target="_blank" href="https://app.eraser.io/workspace/0NrRvaUA3N6qg5UqgB7u" id="edit-in-eraser-github-link"><img alt="Edit in Eraser" src="https://firebasestorage.googleapis.com/v0/b/second-petal-295822.appspot.com/o/images%2Fgithub%2FOpen%20in%20Eraser.svg?alt=media&amp;token=968381c8-a7e7-472a-8ed6-4a6626da5501"></a></p>

## **What am I building?**
>   _September 4th, 2026_ - Commence search and idea...  

- **<u>Must have</u>** CRUD RESTful architect. Spring boot with Java and database etc...
- Must be unique to some aspect.
- Provide service to users
- Must relate to something I enjoy already doing
- require security and cybersecurity concept now or in the future
- Must be a long term project I can work on for most of my career until production.
What is user story:
- Reference video:
[https://youtu.be/M2U4_t_PSRM?si=hRTO4qZLbmp_laMp](https://youtu.be/M2U4_t_PSRM?si=hRTO4qZLbmp_laMp) 
---

## **Brainstorming Idea of product!**
>   _September 9, 2026_ - Did not find anything, spend 4-5hr researching project idea/brainstorming.  

- Looked up suggestion online such as well as on YouTube, Reddit, discord, online forum, and other list of idea found...
- What about Coffee place rating? User can create a rating for coffee place with: name, location, rating, and comment. Read review, update reviews, and delete as needed. The only thing I am trying to find is where can I apply some security into it...
- What about a Role Based Access Control API? Who is this user what they do what access can they have and so on and so forth.  _September 11, 2026_ - I got an idea in the shower!...  
- **Concept:** A friendly user web API application design to achieve user's Manga, Manhwa, Manhua, LN, and Web-novel to favorite source/websites provider. So instead of having multiple website to scanner, official provider or pirated website. My API will create user account and user can create their own archives, make a list of man-books to save from the website instead of book marking them all or making account to providers.
**Title:** I wanted something that pictures a librarian or a bookkeeper of something that clicks right away.
***** Name of product - Monarchives **** THIS IS IT !!! Finally!!**
I can probably make a mascot with Mona being name and librarian vibe

*** **Note:** Something to remember, I provide service to only Manhwa/Manhua/Manga/ LN/ Web-novel - also regarding Resume, <u>give 5 sample test accoun</u>t. No Live Users. ***

GitHub has been created: [github.com/WilmerSoriano/monaarchives](https://github.com/WilmerSoriano/monaarchives) 

Connected Erase.io and github. Testing1,2,3,4... 

- Regarding [Erase.io](https://erase.io/) since erase-labs[bot] keeps replacing my commits, I created a Pull Request where it requires me to push this into different branch and later on GitHub confirm those commit to display my name.
---

## **Planning**
>   September 14, 2026 - Now I need to plan this out a get the material and envision myself of the design, architecture, and all the functionality of product including the tools/material that I need.  

- Sketch an idea out and diagram of everything including library backend frontend. Security and anything to note. September 16, 2026 - continue from previous plan... 
- I created a MainTask.md to help me keep track on what to work on and complete.
- I created 2 UML to help me sort out the classes I am going to be needed, but during the process I encounter an issue: I needed to figure out the relationship between bookmark and filter. After thinking and searching ideas out. We need a 3rd class that will be the creator of bookmarks, delete them, and call upon the filter to sort as needed. But finish watching Deviro before commencing: [https://www.youtube.com/watch?v=M2U4_t_PSRM&t=8852s](https://www.youtube.com/watch?v=M2U4_t_PSRM&t=8852s) 
MAYBE IT'S NOT NECESSARY SINCE WE ARE USING CRUD AND SPRINGBOOT
>  September 18, 2026 - conclusion to "3rd to be or not to be... that is the question" question. 

- In short... we don't need 3rd class (heck even 2nd class might not be needed), will use the service layer handle the filtering and Spring handle the logic. (Less work for me, less CS focus 😒)
- Next, I am going to be designing and gathering necessary tools for the overall role and process of my program. Check out Plan.md (formerly known as MainTask.md).
- Added Design.md
---

## **Design**
- I will be gathering all the tool and design how the overall architecture of my code will look like. I do want to commit to long term process for this project. So having a proper base architecture will be key to long term maintain success. (check out Design.md)
- For next and final work. Gather the HTTP request requirements.

> September 23, 2026 - Finished design
- I finally finished the design aspect of monaarchives. This includes HTTP respond, URL header, JSON and useful comments for future implementation features. (check out Design.md)
- Moving forward I will be moving on to code, which means I won't be updating the Journal as often unless it's major such as completing the CRUD functionality or making huge update. I will be adding the dates and what I worked on that specific date, but nothing crazy details such as fixing syntax issue or making small changes. 

>  September 30, 2026 - The late September update! Making Docker work
- On Friday, September 25. I worked on setting up the environment, but only recorded on github comments.
- I am now working on creating docker, this will help me run both the frontend backend and database correctly in the future without any struggle and also help debug issue earlier on.

- Furthermore, I decide not to work on docker. Doing frontend and docker takes great amount of time. This will be placed last. Instead, today I prepared database and organized file ready to start coding soon.

> October 4, 2026 - Created Enum and Entity.
- I created Enum for status 
- created the entity for bookmarks, next will be to create some constructors to be able to inject bookmark as needed,
some Getters, Setters, and some method for date time management.

> October 7, 2026 - Finished Entity, added Repository, record class
- I finished entity with several methods such as constructors, setters and getters, equals, hashCode, and toString methods.
- I added the Repository folder with repository JPA
- Finally I added the record class that manages the needed Parameters to handle bookmarks and become intermediate between
DTO, and Entity.
- I definitely added lots of comments to help me understand what's going on.

> October 21, 2026 - Massive update
- I completed the base RESTful API architect. *Yay*. During today, I managed to
debug some process related to connecting to server via HTTP and sending a simple
data. [Check out git commit for more details]
- Everything is running as expected the next step is to add some feature, managing more of the data
my API expects, and creating a diagram to better understand what's going on from code to visualization.

> October 23, 2026 - Note Update
- I mostly spend most of my days making sure I understand every aspect of my code and all the notes
added. From Dto and mapper, to Controller, Service, and Repository.
- Next update I want to start adding features to display result back to user. I might create a 
simple frontend to display info

> October 28, 2026 - The Update Request & List feature has been added
- The update request has been created and running. Including exception handling.
I will update to also be dynamic as possible. Including Desc, by date, by state,
by Alpha-bet order etc... 
- The display list of bookmark has been created
- Final step is to add the ability to delete bookmark

> October 30, 2026 - Debugging
- I added Autowired annotation. Encounter an issue where http request for list
resulted in a null. Adding Autowired means that Spring will automatically inject the required 
dependencies (beans) at runtime using its Dependency Injection mechanism.
- Everything should be working as expected, the following changes are required:
    - Http request: Requires PATCH for partial updates
    - Service layer: requires the ability to change sorting option
    - Spring Boot Database Management: Make the database persistent even after Docker shuts down.
    - Need a UI to continue debugging. 

> November 4, 2026 - Backend complete for now.
- Applied fix to make Docker container Postgres persistent data even after shutdown.
- API now takes PATCH updates
- Working on the UI... 

> November 4, 2026 - Making the UI come to live
- make huge update changes to CSS file and App.TSX file this includes:
    - Removing unnecessary wording.
    - Interactive UI
    - Added edit button to display when hovering 
    - Edit some text
    - feature to block user from adding unnecessary characters
    - Rating now takes in zeros

- I still need to fix text size on all words. At the moment everything
seems to look small.
- Change the color for bookmark, right now the brightness is overtaking everything else in the text
- continue to review and edit UI.

> November 7, 2026 - Ongoing fixing of UI
- Fixed some issue with UI and formatting. (NOTE: I also worked on UI on 11/06)
- Next step is to connect frontend to backend

> November 9, 2026 - Quick note update
- Need to add delete option for bookmark
- Fix the size of the Stars
- Adjust some of the bookmark colors
- Attempt to connect frontend to backend.

> November 10, 2026 - Directory organization, cleaning up code, comments update
- I reorganized the files into separate directory folder for simpler maintenance,
UI logic, and CSS file updates.
- Each file, for most part, got a comment to better understand what the code integration is about.
- Fixed Star size, Added delete button to each bookmark, bookmark got a small color update, 
and update how URL is displayed to user.

- FINALLY... we can start connecting frontend to backend.

> November 12, 2026 - Connection handler
- Added a TypeScript file purposely to communicate with backend 
- Adjusted multiple Typescript files to match my backend Entity, variable name, and methods
- Fixed issue where Spring Boot blocked localhost from React. (Check out Config files for API)
- Added a new Patch HTTP request to track "DateLastClicked" based on user website clicked.

- Next update: Need to add Docker to compile and run Frontend, Backend, and Database.
Might need to add a new feature to displayed which bookmark was last clicked (recently visited)

> November 17, 2026 - Small adjustment
- I created new feature to look up "Recently read" button that display
most recently read based on the website clicked date.
- Fixed Rating button to left margin for better view.

- The next step is of course to add Docker to run my platform, however
testing is required for both backend and frontend. Which will be next in this process.
- Addressing who will be in charge of all platform connection.

> December 2, 2026 - creating a set of Unit Test
- Started to work with Mockito and JUnit testing. Now that I understand how Junit works. I am hopping to finish implementation in a day.
- Fixed issue with JDK and Mockito. (Read Doc for more info: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3)

> December 16, 2026 - Quick update
- Finished and automated Service layer (Only boilerplate). Now moving to Controller layer
- Automated a base Controller class, requires adjusting before moving to other HTTP request test method

> December 18, 2026 - Quick update.v2
- Finished Controller layer.
- Moving to PostgresSQL, Docker, and Repository testing and security.