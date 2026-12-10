#include <stdio.h>

int main(){
    int number[100] = {0};
    int pos = 50, mult = 1;
    FILE *file = fopen("input.txt", "r"); // contains the rotation instructions
    if (file == NULL) {
        printf("Error opening file.\n");
        return 1;
    }
    char input[5];
    while(fgets(input, 5, file)) {
        printf("Position: %d\n", pos);
        printf("Input: %s\n", input);
        if(input[0] != 'L' && input[0] != 'R'){
            continue;
        }
        mult = input[0] == 'L' ? -1 : 1;

        int sum;
        if(input[2] == '\n' || input[2] == '\0'){ // no second digit
            // printf("%d\n", (int)(input[1] - '0'));
            sum = (int)(input[1] - '0');
        }else if(input[3] == '\n' || input[3] == '\0'){ // no third digit
            // printf("%d %d\n", ((int)(input[1] - '0'))*10, (int)(input[2] - '0'));
            sum = (int)(input[1] - '0')*10 + (int)(input[2] - '0');
        }else{
            // printf("%d %d %d\n", ((int)(input[1] - '0'))*100, ((int)(input[2] - '0'))*10, (int)(input[3] - '0'));
            sum = (int)(input[1] - '0')*100 + (int)(input[2] - '0')*10 + (int)(input[3] - '0');
        }

        // printf("New Position = %d * %d\n", mult, sum);
        number[0] += sum / 100;
        int old_pos = pos;
        // if(pos == 0 && mult == -1 && sum % 100 > 1) number[0]--;
        pos += mult * (sum % 100);
        printf("New Position: %d\n", pos);

        if(pos < 0){
            pos = (pos % 100) == 0 ? 0 : 100 + (pos % 100);
        }
        else if(pos > 99){
            pos = pos % 100;
        }
        printf("Final Position: %d\n", pos);
        number[pos]++;
        if((mult == -1 && old_pos > 0 && pos > old_pos) || (mult == 1 && pos > 0 && pos < old_pos)){ // wraparound case
            number[0]++;
        }
        printf("Number of 0s: %d\n\n", number[0]);

        // reset input to avoid reading the same value again
        input[0] = '\0';
        input[1] = '\0';
        input[2] = '\0';
        input[3] = '\0';
        input[4] = '\0';
    }
    fclose(file);

    printf("\nFinal Number of 0s: %d\n", number[0]);
    return 0;
}
