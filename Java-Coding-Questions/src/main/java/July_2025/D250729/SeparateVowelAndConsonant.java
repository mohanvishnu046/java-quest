package July_2025.D250729;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SeparateVowelAndConsonant {

    private static final Logger log = LoggerFactory.getLogger(SeparateVowelAndConsonant.class);
    public static void main(String[] args) {
        String str = "mohan vishnu chellanki";
        String vowelChar="aeiouAEIOU";
        int consonant=0,vowel=0;
        for(char c:str.toCharArray()){
            if(vowelChar.indexOf(c)!=-1)
                vowel++;
            else if(Character.isLetter(c))
                consonant++;
        }
        log.info("vowel : {} and consonants : {}",vowel,consonant);
    }
}
