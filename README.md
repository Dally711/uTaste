@startuml
title Modèle conceptuel — uTaste — Livrable 4 (Vendeur)

hide circle
skinparam classAttributeIconSize 0
skinparam classMethodFontSize 11
skinparam classAttributeFontSize 11

' ------------ USERS -------------
class User {
- id : int
- firstName : String
- lastName : String
- email : String
- password : String
- role : Role

+ getId() : int
+ getEmail() : String
+ getRole() : Role
  }

enum Role {
ADMINISTRATOR
CHEF
WAITER   ' utilisé comme Vendeur
}

' ------------ RECIPES -------------
class Recipe {
- id : int
- name : String
- description : String
- imagePath : String

+ getId() : int
+ getName() : String
+ getDescription() : String
+ getImagePath() : String

+ setId(int)
+ setName(String)
+ setDescription(String)
+ setImagePath(String)

+ getIngredients() : List<Ingredient>   ' méthode logique pour UML
+ getSales() : List<Sale>               ' méthode logique pour UML
  }

' ------------ INGREDIENTS -------------
class Ingredient {
- id : int
- title : String
- description : String
- qrCode : String
- barcode : String
- quantity : String
- nutritionInfo : String

+ getId() : int
+ getTitle() : String
+ getQuantity() : String
  }

' ------------ SALES (NOUVEAU) -------------
class Sale {
- id : int
- date : String
- rating : int
- comment : String
- quantity : int

+ getId() : int
+ getRating() : int
+ getComment() : String
+ getQuantity() : int
  }

' ------------ RELATIONS -------------
Recipe "1" --> "*" Ingredient : getIngredients()
Recipe "1" --> "*" Sale : getSales()

@enduml