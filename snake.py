import pygame
import sys
import turtle as t
import random as r
import time
from turtle import *

pygame.init()
#var games congig
wn = t.Screen()
wn.bgcolor("gray90")
wn.setup(width=600,height=600)
song = "Explosion+3.wav"
frontSettings=("Arial",80,"bold")
leftPoints=0
rightPoints=0
winstatment = 0
head = t.Turtle(shape="square")
head.speed(0)
head.penup()
head.direction = "stop"
head.color("crimson")
head.teleport(-200,0)
colormode(255)
#scorehead
lScore = t.Turtle(visible=False)
lScore.color("crimson")
lScore.speed(0)
lScore.teleport(-280,190)
lScore.write(leftPoints,font=frontSettings)
#face
face = t.Turtle(shape="square")
face.speed(0)
face.penup()
face.direction = "stop"
face.color("blue")
face.teleport(200,0)
#scoreface
rScore = t.Turtle(visible=False)
rScore.color("blue")
rScore.speed(0)
rScore.teleport(220,190)
rScore.write(rightPoints,font=frontSettings)
#food
food = t.Turtle(shape="turtle")
food.speed(0)
food.penup()
food.teleport(r.randint(0,100),r.randint(0,100))
food.color("tomato")
#win setter
winScore = t.Turtle(visible=False)
winScore.color("Gold")
winScore.speed(0)
winScore.teleport(-1180,1190)
winScore.write(winstatment,font=frontSettings)


delay = 0.05
bodyParts=[]
faceParts=[]
#move
def playsound():
    pygame.mixer.init()
    pygame.mixer.music.load(song)
    pygame.mixer.music.play()
def move():
    if head.direction == "up":
        head.sety(head.ycor()+20)
        head.setheading(90)#reste the y value
    elif head.direction == "down":
        head.sety(head.ycor()-20) #reste the y value
        head.setheading(270)
    elif head.direction == "left":
        head.setx(head.xcor()-20) #reste the y value
        head.setheading(180)
    elif head.direction == "right":
        head.setx(head.xcor()+20) #reste the y value
        head.setheading(0)
        
def moveFace():
    if face.direction == "up":
        face.sety(face.ycor()+20)
        face.setheading(90)#reste the y value
    elif face.direction == "down":
        face.sety(face.ycor()-20) #reste the y value
        face.setheading(270)
    elif face.direction == "left":
        face.setx(face.xcor()-20) #reste the y value
        face.setheading(180)
    elif face.direction == "right":
        face.setx(face.xcor()+20) #reste the y value
        face.setheading(0)    
        
def up():
    if head.direction!="down":
        head.direction="up"

def down():
    if head.direction!="up":
        head.direction="down"

def left():
    if head.direction!="right":
        head.direction="left"
    
def right():
    if head.direction!="left":
        head.direction="right" 
    

def faceup():
    if face.direction!="down":
        face.direction="up" 

def facedown():
    if face.direction!="up":
        face.direction="down"
        
def faceleft():
    if face.direction!="right":
        face.direction="left"
        
def faceright():
    if face.direction!="left":
        face.direction="right"

def hideTheBodyParts():
    global leftPoints
    global bodyParts
    global delay
    head.teleport(0,0)
    head.direction="stop"
    delay = 0.1
    if leftPoints >= 0:
        leftPoints += 1
        lScore.clear()
        lScore.write(leftPoints,font=frontSettings)
    for eachBodyPart in bodyParts:
        eachBodyPart.hideturtle()
    bodyParts=[]
    
def hideTheFaceParts():
    global rightPoints
    global faceParts
    global delay
    face.teleport(0,0)
    face.direction="stop"
    delay = 0.1
    rightPoints += 1
    rScore.clear()
    rScore.write(rightPoints,font=frontSettings)
    for eachFacePart in faceParts:
        eachFacePart.hideturtle()
    faceParts=[]
    
    
    
wn.onkeypress(up,"w")
wn.onkeypress(down,"s")
wn.onkeypress(left,"a")
wn.onkeypress(right,"d")
wn.onkeypress(faceup,"Up")
wn.onkeypress(facedown,"Down")
wn.onkeypress(faceleft,"Left")
wn.onkeypress(faceright,"Right")
wn.listen()
    
while True:
    wn.update()
    if head.ycor()>290 or head.ycor()<-290 or head.xcor()>290 or head.xcor()<-290:
        head.teleport(0,0)
        for eachBodypart in bodyParts:
            eachBodypart.hideturtle()
        head.direction="stop"
        bodyParts=[]
        leftPoints += 1
        lScore.clear()
        lScore.write(leftPoints,font=frontSettings)
        delay = 0.1
    if face.ycor()>290 or face.ycor()<-290 or face.xcor()>290 or face.xcor()<-290:
        face.teleport(0,0)
        for eachfacepart in faceParts:
            eachfacepart.hideturtle()
        face.direction="stop"
        faceParts=[]
        rightPoints += 1
        rScore.clear()
        rScore.write(rightPoints,font=frontSettings)
        delay = 0.1
    #winne score
    if leftPoints == 10:
        winstatment = "Blue wins"
        delay = 100
        winScore.teleport(-100,0)
        winScore.clear()
        winScore.write("Blue Wins",font=frontSettings)
        leftPoints = 0
    if rightPoints == 10:
        winstatment = "Red wins"
        delay = 100
        winScore.teleport(-100,0)
        winScore.clear()
        winScore.write("Red Wins",font=frontSettings)
        leftPoints = 0
    #food colision
    if head.distance(food) < 20:
        food.teleport(r.randint(-290,290),r.randint(-290,290))
        bodyPart = t.Turtle(shape="square")
        bodyPart.speed(0)
        bodyPart.penup()
        bodyParts.append(bodyPart)
        for eachBodyPart in bodyParts:
            bodyPart.color(r.randint(255,255),r.randint(1,150),r.randint(1,125))
        playsound()
    if face.distance(food) < 20:
        food.teleport(r.randint(-290,290),r.randint(-290,290))
        facePart = t.Turtle(shape="square")
        facePart.speed(0)
        facePart.penup()
        faceParts.append(facePart)
        for eachFacePart in faceParts:
            facePart.color(r.randint(1,125),r.randint(1,150),r.randint(255,255))
        playsound()
    
        
    for i in range(len(bodyParts)-1,0,-1):
        newX=bodyParts[i-1].xcor()
        newY=bodyParts[i-1].ycor()
        bodyParts[i].teleport(newX,newY)
    if len(bodyParts)>0:
        newX = head.xcor()
        newY = head.ycor()
        neck = bodyParts[0]
        neck.teleport(newX,newY)
    for f in range(len(faceParts)-1,0,-1):
        fnewX=faceParts[f-1].xcor()
        fnewY=faceParts[f-1].ycor()
        faceParts[f].teleport(fnewX,fnewY)
    if len(faceParts)>0:
        fnewX = face.xcor()
        fnewY = face.ycor()
        fneck = faceParts[0]
        fneck.teleport(fnewX,fnewY)
        
        
    move()
    moveFace()
    
    for eachBodyPart in bodyParts:
        if head.distance(eachBodyPart)<10:
                hideTheBodyParts()
        for eachFacePart in faceParts:
            if head.distance(eachFacePart)<10:
                hideTheBodyParts() 
    for eachFacePart in faceParts:
        if face.distance(eachFacePart)<10:
                hideTheFaceParts()
        for eachBodyPart in bodyParts:
            if face.distance(eachBodyPart)<10:
                hideTheFaceParts()
    time.sleep(delay)


wn.mainloop()