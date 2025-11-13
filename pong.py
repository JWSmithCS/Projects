import turtle as t 
import random as r

wn=t.Screen()
wn.screensize(1100,700)
wn.bgcolor("green4")
ball = t.Turtle(shape="turtle")
ball.color("ivory")
ball.penup()
ball.speed(0)
speed = 20
leftPoints,rightPoints = 0,0
winstatment=(" ")

frontSettings=("Arial",80,"bold")
#left player or player blue
leftPlayer = t.Turtle("square")
leftPlayer.color("blue")
leftPlayer.penup()
leftPlayer.speed(0)
leftPlayer.turtlesize(4,1)                   #turtlesize will stretch the turtle
leftPlayer.setx(-1000/2+10)

lScore = t.Turtle(visible=False)
lScore.color("blue")
lScore.speed(0)
lScore.teleport(-1100/4,700/4)
lScore.write(leftPoints,font=frontSettings)

rightPlayer = t.Turtle("square")
rightPlayer.color("goldenrod")
rightPlayer.penup()
rightPlayer.speed(0)
rightPlayer.turtlesize(4,1)                   #turtlesize will stretch the turtle
rightPlayer.setx(1000/2-10)

rScore = t.Turtle(visible=False)
rScore.color("orange")
rScore.speed(0)
rScore.teleport(1100/4,700/4)
rScore.write(rightPoints,font=frontSettings)

scoreprint = rScore = t.Turtle(visible=False)
winstatment = t.Turtle(visible=False)
winstatment.color("orange")
winstatment.speed(0)
winstatment.teleport(1100/2,770/2)
winstatment.write("",font=frontSettings)

wn.bgcolor("green4")

def drawCourt():
    painter = t.Turtle(visible=False)
    painter.speed(0)
    painter.color("ivory4")
    painter.setheading(0)
    #finland flag
    painter.teleport(-500,-300)
    painter.fd(1000)
    painter.teleport(-500,300)
    painter.fd(1000)
    painter.teleport(0,-300)
    painter.setheading(90)
    drawstats = 0
    for i in range(23):
        if drawstats == 0:
            painter.pendown()
            drawstats = 1
        elif drawstats == 1:
            painter.penup()
            drawstats = 0
        painter.fd(26.0869565217)


def resetBall():
    global speed
    ball.setposition(0,0)
    if r.randint(0,1) == 0:
        ball.seth(r.randint(-30,30))
    else:
        ball.seth(r.randint(150,210))

def leftUp():
    global leftPlayer
    leftPlayer.sety(leftPlayer.ycor()+20)
    if leftPlayer.xcor() >= 550:
        leftPlayer.setposition(0,0)
def leftDown():
    global leftPlayer
    leftPlayer.sety(leftPlayer.ycor()-20)
    if leftPlayer.xcor() >= -550:
        leftPlayer.setposition(0,0)
def rightUp():
    leftPlayer.sety(leftPlayer.ycor()+20)
    if leftPlayer.xcor() >= 550:
        leftPlayer.setposition(0,0)
def rightDown():
    leftPlayer.sety(leftPlayer.ycor()-20)
    if leftPlayer.xcor() <= -550:
        leftPlayer.setposition(0,0)
    
def collideWithPaddles(paddle,ball):
    print('paddle collision')
    if paddle.distance(ball)<20:
        ball.seth(180-ball.heading())
        if ball.xcor()>0:
            ball.setx(ball.xcor()-5)
        else:
            ball.setx(ball.xcor()+5)
        ball.fd(10)

def moveTheBall():
    global leftPoints,rightPoints
    ball.fd(speed)
    if ball.xcor() >= 550:
        rightPoints += 1
        rScore.clear()
        rScore.write(rightPoints,font=frontSettings)
        resetBall()
        winTheGame()
    elif ball.xcor() <= -550:
        leftPoints += 1
        lScore.clear()
        lScore.write(leftPoints,font=frontSettings)
        resetBall()
        winTheGame()
    x,y = ball.position()
    if y>=700/2 or y<=-700/2:
        ball.seth(-ball.heading())

    if x>=1100/2 or x<=-1100/2:
        resetBall()
    collideWithPaddles(leftPlayer,ball)
    collideWithPaddles(rightPlayer,ball)
    rightPlayer.goto(1000/2-10,ball.ycor())

    wn.ontimer(moveTheBall,speed)
def winTheGame():
    global leftPoints,rightPoints,winstatment,speed
    if leftPoints >= 10:
        speed = 0
        winstatment.clear()
        winstatment.write("left player wins",font=frontSettings)
    elif rightPoints >= 10:
        speed = 0
        winstatment.clear()
        winstatment.write("right player wins",font=frontSettings)

wn.onkeypress(resetBall,"r")
wn.onkeypress(leftUp,"w")
wn.onkeypress(leftDown,"s")
wn.onkeypress(rightUp,"Up")
wn.onkeypress(rightDown,"Down") 
    
    
wn.onkeypress(resetBall,"r")
wn.listen()
drawCourt() 
moveTheBall()



wn.mainloop()