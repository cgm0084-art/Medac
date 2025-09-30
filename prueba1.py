edad=int(input("cual es tu edad? "))
if edad < 18:
    print("eres menor de edad")
else:
    print("eres mayor de edad")
estatura=float(input("cual es tu estatura? "))
if estatura < 1.70:
    print("eres bajito")
else:
    print("eres alto")
peso=float(input("cual es tu peso? "))
if peso < 70:
    print("estas delgado")  
elif peso > 70 and peso < 90:
    print("entras en media")
else:
    print("estas gordito")