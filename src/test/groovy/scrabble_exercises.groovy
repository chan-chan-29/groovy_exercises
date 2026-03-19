import org.codehaus.groovy.ast.stmt.IfStatement

//Score Mapping for Each Letters
def value1 = ['A','E','I','O','U','L','N','R','S','T']   //Score is 1
def value2 = ['D','G']                                   //Score is 2
def value3 = ['B','C','M','P']                           //Score is 3
def value4 = ['F','H','V','W','Y']                       //Score is 4
def value5 = ['K']                                       //Score is 5
def value6 = ['J','X']                                   //Score is 8
def value7 = ['Q','Z']                                   //Score is 10

while (true) {
    //INPUT A WORD
    print "Enter a word : "
    def input = System.in.newReader().readLine()         //Read the inputted word

    if (input.equalsIgnoreCase("EXIT")) {
        //This condition is to make the scripts running until "EXIT" word is trigger to stop the scripts
        println("Thank you for using me!")
        break
    }

    input = input.replaceAll("[^A-Za-z]", "").toUpperCase()     //replaceAll - this is used to remove spaces, numbers and special char between letters
                                                                                 //toUpperCase - converts all letters to UpperCases
    def inputlength = input.length()                     //Get the length of the remaining letters or word
    def perLetter = input.toList()               //List the strings (Per Letter)
    def score = 0                                    //Set Initial Score as 0
    def total = 0                                    //Set Initial Score as 0

    //LOOP FOR SCORING PER LETTER
    for (int i = 0; i < inputlength; i++) {
        if (perLetter[i] in value1) score = 1
        if (perLetter[i] in value2) score = 2
        if (perLetter[i] in value3) score = 3
        if (perLetter[i] in value4) score = 4
        if (perLetter[i] in value5) score = 5
        if (perLetter[i] in value6) score = 8
        if (perLetter[i] in value7) score = 10

        println perLetter[i] + " = " + score + " point/s"
        total += score
    }
    println "\nTotal Score: $total"
}