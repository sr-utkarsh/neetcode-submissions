My first approach was to :
1. traverse through the char array
2. if char is not in map, put the char along with it's index in the map
3. if char is present, replace the value with the current index
4. maintain a len variable, and subtract the value of len by the value of char in the map, if present.
5. also maintain a max variable to keep the record of the max len


However, it had various corner cases and was giving incorrect calculation due to subtraction.

Simpler approach was to reducing the substring, by maintaining a start variable. 

As soon as we encounter a duplicate char, we update the value of start variable, and we calculate the value of len by subtracting 
current index to start index

rest was same
