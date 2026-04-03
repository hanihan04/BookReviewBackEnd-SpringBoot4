# Project Book Review BackEnd With SpringBoot 4

A Rest API project about Book Reviews with Spring Boot framework (ver 4.0.2) which implements JWT-based authentication and role-based authorization, and also support caching data with Redis.

## ✨ Features : 
- **JWT Authentication** 
- **User Management** - including : Register New User, Login User, Get All Users, Get Users Profile, InActive User, Activated User, Delete User, Update User, Forget Password, Change Password, . 
- **Book List Management** - including : Add New Book, Get All Books, Get Book By Id, Update Book, Delete Book, and Delete Book By Book Title & Write Name.
- **Review Management** - including : Get All Reviews, Add New Review of Book, Get All Reviews of The Book (By Book Id), Get Review Detail, Update Review, and Delete Review.
- **Supported by caching data with Redis**
  

## 🛠️ Tech Stack : 
- Java ver. 17
- Maven 
- Spring Boot ver. 4.0.2
- Spring Web (Dependency)
- Spring Boot DevTools (Dependency)
- Lombok (Dependency)
- Spring Data JPA (Dependency)
- PostgreSQL Driver (Dependency)
- Spring Security (Dependency)
- JWT ver. 0.12.5 (Dependency)
- Redis (Dependency)
- jackson datatype jsr310 (Dependency)
- PostgreSQL - Database
- Redis - Caching Data
  

## 🪜 Preparation : 
1. Clone via git or download this project.
2. Make sure you have installed PostgreSQL and Redis.
3. Run PostgreSQL on your local, and Create Database with name "books_review" on PostgreSQL.
4. Run Redis on your local.
5. **Configure** - On project's file "application.properties" (path: brev\brev\src\main\resources), modified the value of spring.datasource.username & spring.datasource.password according to your environment conditions of local PostgreSQL. You also may change the other value like app.jwt.secret and app.jwt.expiration-ms if needed.
6. Build & run the project with your IDEA.

## 🧪 API Test : 
Once the API running, you can try using Postman hit on "http://localhost:8081" and combinated it with endpoint bellow. Example : 
| POST | http://localhost:8081/api/register |
|------|------------------------------------|

### 🔓 Authentication Endpoints 
#### 🙍‍♂️ User Management
| Method | EndPoint | Auth Required |
|--------|----------|---------------|
| `POST` | `/api/register` | ❌ |
| `POST` | `/api/login` | ❌ |



### 🔐 Authorization Endpoints 
#### 🙍‍♂️ User Management
| Method | EndPoint | USER | ADMIN | Body Request Required |
|--------|----------|------|-------|-----------------------|
| `GET` | `/api/user-mgmt` | ✅ | ✅ | ❌ |
| `POST` | `/api/user-mgmt/activate-user/{username}` | ❌ | ✅ | ❌ |
| `DELETE` | `/api/user-mgmt/{username}` | ✅ when userId = username | ✅ | ❌ |
| `DELETE` | `/api/user-mgmt/delete-user/{username}` | ❌ | ✅ | ❌ |
| `PUT` | `/api/user-mgmt/{username}` | ✅ when username = username | ✅ | ✅ |
| `GET` | `/api/user-mgmt/{username}` | ✅ when username = username | ✅ | ❌ | 
| `POST` | `/api/user-mgmt/forgetPassword` | ✅ when username = username | ✅ | ✅ |
| `POST` | `/api/user-mgmt/changePassword` | ✅ when username = username | ✅ when username = username | ✅ |

#### 📚 Book List Management 
| Method | EndPoint | USER | ADMIN | Body Request Required |
|--------|----------|------|-------|-----------------------|
| `GET` | `/api/books` | ✅ | ✅ | ❌ |
| `GET` | `/api/books/{bookId}` | ✅ | ✅ | ❌ | 
| `POST` | `/api/books` | ✅ | ✅ | ✅ |
| `PUT` | `/api/books/{bookId}` | ✅  | ✅ | ✅ | 
| `DELETE` | `/api/books/{bookId}` | ❌ | ✅ | ❌ |
| `DELETE` | `/api/books/delete-by-title-writer` | ❌ | ✅ | ✅ |

#### 🗨️ Review Management
| Method | EndPoint | USER | ADMIN | Body Request Required |
|--------|----------|------|-------|-----------------------|
| `GET` | `/api/books/reviews` | ✅ | ✅ | ❌ |
| `POST` | `/api/books/{bookId}/review` | ✅ | ✅ | ✅ |
| `GET` | `/api/books/{bookId}/reviews` | ✅ | ✅ | ❌ |
| `GET` | `/api/books/reviews/{reviewId}` | ✅ | ✅ | ❌ |
| `PUT` | `/api/books/reviews/{reviewId}` | ✅ when userId = username | ✅ when userId = username | ✅ | 
| `DELETE` | `/api/books/reviews/{reviewId}` | ✅ when userId = username | ✅ | ❌ |


#SpringBoot4 #Java17 #Maven #PostgreSQL #Lombok #JWT #Redis #Docker 
