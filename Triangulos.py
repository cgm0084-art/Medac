num1=input(("Ingrese el lado A del triangulo: "))
num2=input(("Ingrese el lado B del triangulo: "))
num3=input(("Ingrese el lado C del triangulo: "))
num1=int(num1)
num2=int(num2)
num3=int(num3)
if num1==num2 and num2==num3:
    print("El triangulo es equilatero")
elif num1==num2 or num1==num3 or num2==num3:
    print("El triangulo es isosceles")
else:
    print("El triangulo es escaleno")