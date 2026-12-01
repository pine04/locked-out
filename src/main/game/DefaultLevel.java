package game;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class representing the default level of the game with normal difficulty.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class DefaultLevel extends Level {
    private static final int PLAYER_INVENTORY_SIZE = 5;

    @Override
    public void initializeLevel() {
        Map<String, Location> locations = initializeLocations();
        initializeItems(locations);
        initializeCharacters(locations);
        initializeFixtures(locations);

        Location startingLocation = locations.get("f2Hallway");
        Inventory inventory = new Inventory(PLAYER_INVENTORY_SIZE);
        player = new Player(startingLocation, inventory);
    }

    @Override
    public void start() {
        System.out.println("""
                                   Welcome to Brussels! You've just arrived in the city to begin your university adventure, and things are off to a pretty good start. Your new apartment building has everything you could ask for: friendly neighbours, decent facilities and a great location. Well, almost everything.
                                   
                                   There's just one problem: the automatic door lock. Somehow, you've managed to leave your keys inside your room, and now you're stuck outside with no way of getting in. You could call the building's emergency service, but a €50 fee seems like a ridiculous amount to pay for such a silly mistake.
                                   
                                   Instead, you've decided to take matters into your own hands. Your room has a window, and surely there's a way to get inside through it. With a bit of luck, some helpful neighbours and whatever useful things you can find around the building, you might just pull this off.
                                   
                                   Time to explore, make some friends and get creative. After all, you've got a room to get into and €50 worth of groceries to buy!
                                   
                                   Enter 'help' to see all available commands.""");
    }

    /**
     * Creates the locations for this level and link them together.
     *
     * @return A map where the keys are the location names and the values are the locations themselves.
     */
    private Map<String, Location> initializeLocations() {
        Map<String, Location> locations = new HashMap<>();

        // Floor 2
        Location alexRoom = new Location("Alex's Room",
                                         "The room is small and rather dim, with the curtains almost entirely drawn despite it being daytime. A neatly made bed sits against one wall, while a desk covered in books and computer equipment occupies the opposite corner. There are a few posters on the walls, although they're positioned in a way that makes the room feel more private than personal. Everything is surprisingly tidy, and there's barely anything lying around. It looks like someone who prefers spending time alone has made this place their own.");
        Location f2Hallway = new Location("F2 Hallway",
                                          "The hallway is fairly quiet, with the occasional sound of footsteps or muffled music coming from one of the rooms. The walls are painted a slightly faded shade of white, and a few notices from the building management are pinned to a board near the stairs. There are four doors along the hallway, each with a small nameplate or sign indicating what's inside. A couple of pairs of shoes have been left outside the doors, suggesting that people here aren't particularly strict about keeping the place tidy. The lighting is a little too bright for this time of evening, but at least everything is easy to see.");
        Location julianRoom = new Location("Julian's Room",
                                           "Julian's room is noticeably more lived-in than some of the other rooms in the building. A few hoodies are scattered across a chair, and empty snack packets sit on the desk next to an open laptop. There's a small collection of photographs and postcards pinned to the wall, most of which seem to feature friends or places he's visited. His bed is unmade, and a speaker in the corner is quietly playing some music. The room has a welcoming atmosphere, even if it could probably use a bit of cleaning.");
        Location f2Toilet = new Location("F2 Toilet",
                                         "This is a small, functional toilet with little room for anything beyond the essentials. The walls are covered in plain white tiles, and a small sink sits beside the toilet. A slightly crooked mirror hangs above the sink, showing a few water stains around its edges. There's a faint smell of cleaning products, suggesting that someone has made an effort to keep the place presentable. It's nothing special, but it gets the job done.");
        Location f2Bathroom = new Location("F2 Bathroom",
                                           "The bathroom is fairly spacious, with a shower, bathtub, sink and toilet all squeezed into the same room. The floor tiles are a little cold underfoot, and a bathmat sits in front of the bathtub. A few bottles of shampoo and shower gel have been left on a shelf, although it's hard to tell who they belong to. The mirror above the sink is slightly foggy around the edges, and the ventilation fan makes a constant humming noise. It's a decent bathroom, provided nobody else is waiting to use it.");
        locations.put("alexRoom", alexRoom);
        locations.put("f2Hallway", f2Hallway);
        locations.put("julianRoom", julianRoom);
        locations.put("f2Toilet", f2Toilet);
        locations.put("f2Bathroom", f2Bathroom);

        // Floor 1
        Location f1Hallway = new Location("F1 Hallway",
                                          "The hallway is a little narrower than the one upstairs, but it's clean and reasonably well lit. A large window at the end lets in some natural light, although the view is mostly of the neighbouring buildings. Someone has placed a small potted plant near the wall, and it seems to be doing surprisingly well despite the lack of sunlight. There are a couple of doors along the hallway, leading to the shared bathroom and toilet. At the moment, the most noticeable thing here is a half-assembled IKEA shelf taking up a good chunk of the floor.");
        Location f1Bathroom = new Location("F1 Bathroom",
                                           "This bathroom is fairly simple, with a shower, sink and bathtub arranged along the tiled walls. A small cabinet beneath the sink holds a collection of cleaning products and spare toilet paper. The shower curtain has a rather questionable pattern, and the bathmat looks like it has seen better days. There's a window near the ceiling that lets in a little daylight, though it doesn't offer much of a view. Overall, it's a perfectly usable bathroom, even if nobody would call it luxurious.");
        Location f1Toilet = new Location("F1 Toilet",
                                         "The toilet is small and straightforward, with a toilet, sink and a narrow shelf above it. Someone has left a nearly empty bottle of hand soap beside the sink, and a spare roll of toilet paper sits on the shelf. The walls are tiled in a slightly unpleasant shade of beige that probably hasn't been fashionable for decades. A small ventilation fan rattles quietly overhead. There's not much else to say about the place.");
        locations.put("f1Hallway", f1Hallway);
        locations.put("f1Bathroom", f1Bathroom);
        locations.put("f1Toilet", f1Toilet);

        // Floor 0
        Location f0Hallway = new Location("F0 Hallway",
                                          "The ground-floor hallway feels a little more official than the rest of the building. The walls are decorated with framed notices about maintenance schedules, building rules and various upcoming inspections. A small table sits against one wall, covered in leaflets that nobody seems particularly interested in reading. The hallway is usually quite busy, as residents pass through on their way in and out of the building. A few doors lead to the building's office, maintenance room and one of the residents' apartments.");
        Location office = new Location("Office",
                                       "The office is a fairly small room, but it's packed with paperwork, filing cabinets and various administrative odds and ends. A large desk dominates the centre of the room, with a computer monitor, a telephone and several neatly stacked folders on top. There's a calendar hanging on the wall, covered in handwritten reminders and appointments. A framed certificate and a rather stern-looking clock sit behind the desk. The room is tidy, although it has the slightly uncomfortable atmosphere of a place where you're more likely to get told off than helped.");
        Location maintenanceRoom = new Location("Maintenance Room",
                                                "The maintenance room is cluttered with tools, spare parts and various bits of equipment used to keep the building running. A workbench sits against the back wall, covered in screwdrivers, pliers, bolts and things that are difficult to identify. Shelves along the sides hold everything from lightbulbs to spare door handles. There's a faint smell of dust and machine oil in the air. Despite the mess, everything seems to have its place, and it's clear that someone spends a fair amount of time working here.");
        Location emmaRoom = new Location("Emma's Room",
                                         "Emma's room is cosy and fairly minimal, with soft lighting and a few plants arranged around the windowsill. Her bed is neatly made, although a couple of clothes have been left draped over a chair. A small desk sits near the window, with notebooks, pens and a half-finished cup of tea scattered across it. There are a few photographs and small decorations on the walls, giving the room a personal touch without making it feel crowded. Something seems slightly out of place, though, as if she's been searching for something and hasn't quite finished putting everything back.");
        locations.put("f0Hallway", f0Hallway);
        locations.put("office", office);
        locations.put("maintenanceRoom", maintenanceRoom);
        locations.put("emmaRoom", emmaRoom);

        // Floor -1
        Location fNeg1Hallway = new Location("F-1 Hallway",
                                             "The basement hallway is noticeably cooler than the rest of the building, and the air has a faint smell of detergent and concrete. The walls are painted grey, with a few exposed pipes running along the ceiling. Fluorescent lights provide just enough illumination, although one of them occasionally flickers. A couple of storage boxes have been pushed against the wall, probably waiting for someone to remember they exist. The hallway is quiet, with only the distant hum of machinery breaking the silence.");
        Location kitchen = new Location("Kitchen",
                                        "The communal kitchen is one of the more welcoming spaces in the building. A large table sits in the middle of the room, surrounded by mismatched chairs that have clearly been collected over the years. The counters are lined with kitchen appliances, spice jars and the occasional abandoned mug. A noticeboard near the fridge is covered in handwritten reminders about cleaning duties and food that shouldn't be left to expire. The room smells faintly of whatever someone last cooked, and there's usually something happening here, even at odd hours.");
        Location laundryRoom = new Location("Laundry Room",
                                            "The laundry room is a fairly basic space, with several washing machines and dryers lined up against the walls. A couple of plastic laundry baskets have been left on top of the machines, and someone has forgotten a lonely sock on the floor. There's a folding table in the corner, although it seems to be used more for storing detergent than folding clothes. The room is warm and slightly humid, with the constant smell of fabric softener in the air. Unfortunately, the door is kept locked by building management, so getting in isn't quite as straightforward as it should be.");
        locations.put("fNeg1Hallway", fNeg1Hallway);
        locations.put("kitchen", kitchen);
        locations.put("laundryRoom", laundryRoom);

        // Connect the locations
        Location.connect(f2Hallway, alexRoom, "pizza");
        Location.connect(f2Hallway, julianRoom);
        Location.connect(f2Hallway, f2Toilet);
        Location.connect(f2Hallway, f2Bathroom);

        Location.connect(f2Hallway, f1Hallway);
        Location.connect(f1Hallway, f1Bathroom);
        Location.connect(f1Hallway, f1Toilet);

        Location.connect(f1Hallway, f0Hallway);
        Location.connect(f0Hallway, office);
        Location.connect(f0Hallway, maintenanceRoom);
        Location.connect(f0Hallway, emmaRoom);

        Location.connect(f0Hallway, fNeg1Hallway);
        Location.connect(fNeg1Hallway, kitchen);
        Location.connect(fNeg1Hallway, laundryRoom, "laundry room key");

        return locations;
    }

    /**
     * Adds items to the provided locations.
     *
     * @param locations The locations in the level.
     */
    private void initializeItems(Map<String, Location> locations) {
        locations.get("f2Bathroom").addItem(new Item("ring", "A fancy, shiny gold ring."));
        locations.get("f1Bathroom").addItem(new Item("Hair clip", "A beautiful handmade hair clip."));
        locations.get("f1Toilet").addItem(new Item("Shampoo", "Somehow you found this in the toilet..."));
        locations.get("maintenanceRoom")
                .addItem(new Item("screwdriver", "Handy in DIY projects."))
                .addItem(new Item("wire cutter", "Handy in DIY projects."));
        locations.get("kitchen")
                .addItem(new Item("Frozen Pizza Base", "It's frozen solid, but should soften in the oven."))
                .addItem(new Item("Pepperoni", "A classic pizza topping."));
    }

    /**
     * Add characters to the provided locations.
     *
     * @param locations The locations in the level.
     */
    private void initializeCharacters(Map<String, Location> locations) {
        // Alex
        Character alex = new Character("Alex", "Alex",
                                       "Uh... hi. Sorry, I'm not really used to having people over. I guess you must be the new student living here. Anyway, thanks for the pizza. I was actually thinking about ordering one myself, so this is pretty convenient. I'm not much of a talker, but I suppose I owe you one now. Just don't expect me to become the most sociable person in the building overnight.");
        locations.get("alexRoom").addCharacter(alex);

        // Julian
        Character julian = new Character("Julian", "Julian",
                                         "Hey! You're the new person, right? Welcome to the building! I'm Julian, by the way. If you're looking for someone to talk to around here, you've come to the right place. My room is basically the unofficial social hub of the building, although Alex would probably disagree with that. Speaking of Alex, he's actually a pretty good guy once you get to know him. He's just a little... difficult to approach. Honestly, if you want to get on his good side, bring him a pizza. The guy absolutely loves the stuff.");
        locations.get("julianRoom").addCharacter(julian);

        // Gabrielle
        ExchangeTable gabrielleExchangeTable = new ExchangeTable.Builder().addEntry(
                new ExchangeTableEntry.Builder().addItem("screwdriver", ItemConsumption.RETURNED)
                        .maxTimesRewarded(1)
                        .reward(() -> List.of(
                                new Item("Cheese", "A funky-smelling block of cheese that apparently melts well.")))
                        .build()).build();
        Character gabrielle = new Character("Gabrielle", "Gabrielle",
                                            "Oh, hello! Sorry, I wasn't expecting anyone to come by. I'm trying to put this IKEA shelf together, but it's turning out to be more complicated than I thought. The instructions make it look easy, but apparently they forgot to mention that you need a screwdriver. I've checked my apartment twice, and I definitely don't have one. I don't suppose you've seen one lying around somewhere? If you manage to find me one, I'd be happy to give you some really good cheese I bought the other day. It's from a little shop nearby, and it's honestly delicious.",
                                            gabrielleExchangeTable);
        locations.get("f1Hallway").addCharacter(gabrielle);

        // Maria
        ExchangeTable mariaExchangeTable = new ExchangeTable.Builder().addEntry(
                new ExchangeTableEntry.Builder().addItem("ring", ItemConsumption.CONSUMED)
                        .maxTimesRewarded(1)
                        .reward(() -> List.of(
                                new Item("Laundry Room Key", "An old key that opens the door to the laundry room.")))
                        .build()).build();
        Character maria = new Character("Maria", "Maria",
                                        "Yes? What is it? I'm quite busy at the moment, so I hope this won't take long. You've locked yourself out of your apartment? Well, that's unfortunate, but it's hardly a building emergency. You can always call the emergency service, although I believe they've increased their fee to fifty euros. And before you ask, no, I won't be opening the laundry room for you. I've misplaced my ring somewhere in this building, and I won't be leaving this office until I've found it. I've already wasted enough time looking for it, so please don't make this more difficult than it needs to be.",
                                        mariaExchangeTable);
        locations.get("office").addCharacter(maria);

        // Repairman
        Character repairman = new Character("Repairman", "Repairman",
                                            "Hey there! How's it going? You must be one of the new students living here. I'm the building's repairman, so if something breaks, there's a decent chance I'll be the one fixing it. I spend most of my time down here sorting through tools and spare parts. It's not the most exciting job in the world, but I can't complain. Anyway, nice to meet you, and don't hesitate to say hello if you see me around.");
        locations.get("maintenanceRoom").addCharacter(repairman);

        // Emma
        ExchangeTable emmaExchangeTable = new ExchangeTable.Builder().addEntry(
                new ExchangeTableEntry.Builder().addItem("hair clip", ItemConsumption.CONSUMED)
                        .addItem("shampoo", ItemConsumption.CONSUMED)
                        .maxTimesRewarded(1)
                        .reward(() -> List.of(new Item("Tomato Sauce", "Smells Italian.")))
                        .build()).build();
        Character emma = new Character("Emma", "Emma",
                                       "Oh, hi. Sorry, my room's a bit of a mess right now. I've been looking for my hair clip all morning, and somehow I can't find my shampoo bottle either. I'm pretty sure I left them somewhere in here, but I've already checked all the obvious places. It's a little frustrating because I need both of them, and I really don't feel like buying replacements. I might have to ask someone if they've seen them, but I don't want to bother anyone. Anyway, sorry for the mess.",
                                       emmaExchangeTable);
        locations.get("emmaRoom").addCharacter(emma);

        // Stuart
        Character stuart = new Character("Stuart", "Stuart",
                                         "Hey! Just making some pasta for dinner. I thought I'd try something different with the sauce today, but honestly, it's not turning out particularly well. I've tried adding more herbs, a bit of garlic and even some extra tomatoes, but something's still missing. You know what would really save this dish? Emma's tomato sauce. She makes this amazing homemade sauce that goes perfectly with pasta. I've asked her about it before, but I haven't been able to find anything like it in the supermarket. I think she keeps a bottle or two in her room, although I wouldn't go rummaging through her things if I were you.");
        locations.get("kitchen").addCharacter(stuart);
    }

    /**
     * Adds fixtures to the provided locations.
     *
     * @param locations The locations in the level.
     */
    private void initializeFixtures(Map<String, Location> locations) {
        ExchangeTable windowExchangeTable = new ExchangeTable.Builder().addEntry(
                new ExchangeTableEntry.Builder().addItem("wash line", ItemConsumption.CONSUMED)
                        .maxTimesRewarded(1)
                        .sideEffect(this::win)
                        .build()).build();
        Fixture window = new Fixture("window", "Window", windowExchangeTable);
        locations.get("alexRoom").addFixture(window);

        ExchangeTable ovenExchangeTable = new ExchangeTable.Builder().addEntry(
                new ExchangeTableEntry.Builder().addItem("frozen pizza base", ItemConsumption.CONSUMED)
                        .addItem("pepperoni", ItemConsumption.CONSUMED)
                        .addItem("cheese", ItemConsumption.CONSUMED)
                        .addItem("tomato sauce", ItemConsumption.CONSUMED)
                        .reward(() -> List.of(new Item("Pizza", "Great for sharing, or not.")))
                        .build()).build();
        locations.get("kitchen").addFixture(new Fixture("Oven", "Oven", ovenExchangeTable));

        ExchangeTable dryingRackExchangeTable = new ExchangeTable.Builder().addEntry(
                new ExchangeTableEntry.Builder().addItem("wire cutter", ItemConsumption.RETURNED)
                        .reward(() -> List.of(new Item("Wash Line", "It looks as durable as a rope.")))
                        .build()).build();
        locations.get("laundryRoom").addFixture(new Fixture("Drying Rack", "Drying Rack", dryingRackExchangeTable));
    }

    @Override
    protected void win() {
        super.win();
        System.out.println("""
                                   Congratulations! You've done it! After exploring the building, meeting its residents and solving a surprising number of problems along the way, you've finally managed to get back into your room.
                                   
                                   It wasn't exactly the most conventional way to spend an evening, but at least you didn't have to waste €50 on the emergency service. Your neighbours might have a few stories to tell about you tomorrow, but that's a problem for another day.
                                   
                                   You can finally put your feet up, relax and enjoy the comfort of your own room. Welcome to university life in Brussels! Just one piece of advice for next time: don't forget your keys.""");
    }
}
