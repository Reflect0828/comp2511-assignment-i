Blog1:
Before the project started I noticed that satellites and devices have so many types. So I decided to create two abstract classes, Device and Satellite. This allowed for a more flexible design that could easily be extended with their subclass. The principle of abstraction allows my code to be reused and simplified.

Blog2:
In task 2a, because different satellites have different methods of updating positions, I implement the code in each subclass separately. The principle encapsulation was used to manage the state of each satellite, keeping the details of position updating within the satellite class itself. 
The difficulty encountered is how to change the direction of the satellite. Later I learned that the positive and negative angular velocity controls the direction of the satellite.

Blog3:
When working on task 2b, I found that there are very complex logical relationships, such as the use of relay satellites. And the tests provided are not sufficient to test all possibilities. 
So I added some tests myself to test connecting two entities through relay satellites that would otherwise not be able to connect. Also added tests for certain device types not supported by certain satellites.
