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
        printf("Input: %s\n", input);
        printf("Position: %d\t", pos);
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
        pos += mult * sum;
        if(pos < 0){
            pos = (pos % 100) == 0 ? 0 : 100 + (pos % 100);
        }
        else if(pos > 99){
            pos = pos % 100;
        }
        printf("Final Position: %d\n", pos);
        number[pos]++;
        
        // reset input to avoid reading the same value again
        input[0] = '\0';
        input[1] = '\0';
        input[2] = '\0';
        input[3] = '\0';
        input[4] = '\0';
    }
    fclose(file);

    printf("Number of 0s: %d\n", number[0]);
    return 0;
}
