name=input("Enter a String:")
flag=False
n=len(name)
i,j=0,n-1
while i<j:
    if(name[i]==name[j]):
        flag=True
        i+=1
        j-=1
    else:
        flag=False
        break
        
if(flag==True):
    print("Given string is a Palindrom.")
else:
    print("Given string is not a Palindrom.") 
           