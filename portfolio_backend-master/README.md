Basic backend API for a portfolio page. Handles an admin login for protected paths in the frontend. 
Also sotres input data from a form in the react app. This is mostly made to pracitce API security and
ORM standards. As well as to host my portfolio.




Project Structure


 main/
    java/com/oolong/portfolio   # Source code
        config                  #security and DB config
        Customer                #customer logic/end points/Repo
        Login                   #credentials/login logic/login endpoints
     resources/
        application.yml        # Configuration


Configure your database connection in src/main/resources/application.yml
You will have to configure your own. I have not included my config in the repo.

Authentication:
- Register: POST /v1/signUp
- Login: POST /v1/signIn
All other endpoints require a valid JWT in the Authorization header:
Authorization: Bearer <token>

Roadmap / Future Improvements
- Add production database
- Add better CI/CD
- Improve tests
- Add Docker support
