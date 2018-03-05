# EchoGroupProject

We have successfully produced an app that connects to the Informetis API and displays the energy consumption breakdown for a user. The consumption can be viewed overall, by appliance and over time allowing users to really get a feel for where there energy is going. The app compares the user to their past consumption, recommended benchmarks and personal targets to encourage more sustainable usage. This data is analysed and the users are presented with tips in order to help them on this endeavour. Badges can be unlocked which contribute to the unlocking of elements on the users virtual house landscape on the home screen. 

The app is split into 5 screens.
* **Home** - Displays the house landscape, key summary data and “Tip Of The Day”
* **Appliances** - Breaks down energy consumption by appliance
* **Usage** - Reports energy usage over time
* **Badges** - Shows locked and unlocked badges 
* **Tips** - Gives tips for how to reduce consumption specific to the user

## Icons used:
https://www.flaticon.com/packs/space-elements by Freepik
https://www.flaticon.com/free-icon/coal_176598 by Freepik
https://www.flaticon.com/free-icon/cabin_140678 by Smashicons
https://www.flaticon.com/free-icon/sun_146199 by FreePik
https://www.flaticon.com/packs/ecology-5 by FreePik
https://www.flaticon.com/packs/kawaii-animals by FreePik
https://www.flaticon.com/packs/spring-21 by FreePik

FreePik - https://www.flaticon.com/authors/freepik
Smashicons - https://www.flaticon.com/authors/smashicons

## User IDs for testing

The user ID is changed in the UserData file with the line
'''java
public static final String CUSTOMER = "0055_UK00000025";
'''
where the last 2 digits represent the user ID as shown below

* 4 - three fridges
* 6
* 7
* 8 - v.high usage
* 9
* 12-two TVs
* 15- high outlet load usage but crashes on usage
* 16-very high oven use
* 17 - have a heater!!
* 18
* 19
* 21
* 24
* 25 - heater and PV, good variety
* 26
* 27
* 28 - only two categories
* 29 - outlet load
* 30
* 31 - have a humidifier!
* 32-outlet load
* 33
* 34
* 35 - 4 TVs
* 36
* 37
* 39
* 40
* 41 - use their PV
* 42
* 43
* 44
* 49
* 50
* 53
* 55 - heater usage (also 4 appliance badges!)
* 56
* 57
* 58
* 59
* 62
* 66
* 67

Best to use 25, 29, 41, 31, 55

