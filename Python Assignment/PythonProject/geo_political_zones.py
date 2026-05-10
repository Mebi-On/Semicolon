from enum import Enum

class GeoPoliticalZones(Enum):
    NORTHCENTRAL = ["Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau" ]
    NORTHEAST = ["Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"]
    NORTHWEST = ["Kaduna", "Katsina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara"]
    SOUTHEAST = ["Abia", "Anambra", "Ebonyi", "Enugu", "Imo"]
    SOUTHSOUTH = ["Akwa-Ibom", "Bayelsa", "Cross-River", "Delta", "Edo", "Rivers"]
    SOUTHWEST = ["Ekiti", "Lagos", "Osun", "Ondo", "Ogun", "Oyo"]


    def getStates(zone):
        return (GeoPoliticalZones[zone].value)


#print(GeoPoliticalZones.getStates("NORTHEAST"))

user_state = input("Enter your state: ").lower().replace(" ", "-").title()

for zone in GeoPoliticalZones:
    if user_state in zone.value:
        print(zone.name)