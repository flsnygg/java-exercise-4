void main(){
    IO.println("Give me a number less than zero:");
    int number = Integer.parseInt(IO.readln());
    if (number < 0) {
        IO.println("Thank you!");
    }
}