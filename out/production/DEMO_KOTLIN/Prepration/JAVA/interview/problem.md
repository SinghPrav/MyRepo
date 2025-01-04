# Ordered items in the shopping cart/basket

    Item1-> productId=1 category= Biscuit, quantity=3
    Item1-> productId=2 category= Juice, quantity=3
    Item1-> productId=3 category= Chocolate, quantity=8
    Item1-> productId=4 category= Pen, quantity=3
    Business restriction rules
    
    Can not more than 10 quantity of any products- BulkbuyLimit
    Can not buy more than 5 quantity of Biscuit products- BulkbuyLimitCategory
    
    write aTest restriction rule engine to run the restriction check against the shopping cart/basket and return the status as to MET/BREACHED