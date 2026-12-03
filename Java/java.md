Java is has 8 primitive types.

Everything that isn't primitive is essentially a reference type 
    -> A reference type in java refers to a type that does not store the actual data value but instead stores a referencs. 

Java integer primites are signed with no option for unsigned primitives.  


Type casting -> 
    widening casting happens naturally with no requirements 
    but narrowing requires explicit mapping { double u = 1; int x = (int) u; }

    For double -> int conversion no rounding is done, the decimal part is just removed 


Wrapper class -> 
    int     --  Integer
    long    --  Long 
    double  --  Double
    char    --  Character 
    boolean --  Boolean

    Java collections cannot directly store primitives so we need wrapper classes 


