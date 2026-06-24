package bfhl.service;

import bfhl.dto.BfhlRequest;
import bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "shagun_malik_02092004";
    private static final String EMAIL = "shagun3928.beai23@chitkara.edu.in";
    private static final String ROLL_NUMBER = "2310993928";

    @Override
    public BfhlResponse processData(BfhlRequest request) {

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        List<Character> allAlphabetChars = new ArrayList<>();

        int sum = 0;

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int number = Integer.parseInt(item);

                sum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                for (char c : item.toCharArray()) {
                    allAlphabetChars.add(c);
                }

            } else {

                specialCharacters.add(item);
            }
        }

        String concatString =
                createAlternatingReverseString(allAlphabetChars);

        return new BfhlResponse(
                true,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                String.valueOf(sum),
                concatString
        );
    }

    private String createAlternatingReverseString(List<Character> chars) {

        StringBuilder result = new StringBuilder();

        int count = 0;

        for (int i = chars.size() - 1; i >= 0; i--) {

            char ch = chars.get(i);

            if (count % 2 == 0) {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(Character.toLowerCase(ch));
            }

            count++;
        }

        return result.toString();
    }
}