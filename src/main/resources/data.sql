-- Seed data. Runs on every startup, so every insert must be safe to repeat.

INSERT INTO recipes (id, name, portions) VALUES
    ('seedPancake1', 'Pancakes', 4),
    ('seedTomSoup1', 'Tomato Soup', 2),
    ('seedGoulash1', 'Goulash', 4),
    ('seedBrownie1', 'Brownie', 12),
    ('seedChilli01', 'Chili con Carne', 4)
ON CONFLICT (id) DO NOTHING;

INSERT INTO recipe_steps (recipe_id, position, text)
SELECT v.recipe_id, v.position, v.text
FROM (VALUES
    ('seedPancake1', 1, 'Whisk flour, milk and eggs into a smooth batter.'),
    ('seedPancake1', 2, 'Let the batter rest for 10 minutes.'),
    ('seedPancake1', 3, 'Fry thin pancakes in butter over medium heat.'),
    ('seedTomSoup1', 1, 'Roast the tomatoes and garlic at 200°C for 30 minutes.'),
    ('seedTomSoup1', 2, 'Blend with the stock and season with salt and pepper.'),
    ('seedGoulash1', 1, 'Brown the beef in batches in a hot pot with oil.'),
    ('seedGoulash1', 2, 'Fry the onions and garlic until soft, then stir in the paprika and caraway.'),
    ('seedGoulash1', 3, 'Add the beef, tomatoes and stock. Simmer covered for about 2 hours.'),
    ('seedGoulash1', 4, 'Add the potatoes and simmer 20 more minutes. Season with salt and pepper.'),
    ('seedBrownie1', 1, 'Heat the oven to 175°C and line a 20x30 cm pan with baking paper.'),
    ('seedBrownie1', 2, 'Melt the butter and chocolate together.'),
    ('seedBrownie1', 3, 'Whisk the eggs and sugar, then stir in the chocolate mixture.'),
    ('seedBrownie1', 4, 'Fold in the flour, cocoa and salt.'),
    ('seedBrownie1', 5, 'Bake for 20-25 minutes until just set in the middle. Let cool before cutting.'),
    ('seedChilli01', 1, 'Fry the onion, garlic and chili until soft.'),
    ('seedChilli01', 2, 'Add the minced beef and brown it.'),
    ('seedChilli01', 3, 'Stir in the cumin, paprika, tomatoes and tomato paste. Simmer for 30 minutes.'),
    ('seedChilli01', 4, 'Add the kidney beans and simmer 10 more minutes. Season with salt and pepper.')
) AS v(recipe_id, position, text)
WHERE NOT EXISTS (SELECT 1 FROM recipe_steps s WHERE s.recipe_id = v.recipe_id);

INSERT INTO recipe_ingredients (recipe_id, position, name, amount, unit, note)
SELECT v.recipe_id, v.position, v.name, v.amount, v.unit, v.note
FROM (VALUES
    ('seedPancake1', 1, 'Flour', 2.5, 'dl', NULL),
    ('seedPancake1', 2, 'Milk', 6, 'dl', NULL),
    ('seedPancake1', 3, 'Eggs', 3, NULL, NULL),
    ('seedPancake1', 4, 'Salt', NULL, NULL, 'a pinch'),
    ('seedTomSoup1', 1, 'Tomatoes', 800, 'g', NULL),
    ('seedTomSoup1', 2, 'Garlic', 2, 'cloves', NULL),
    ('seedTomSoup1', 3, 'Vegetable stock', 5, 'dl', NULL),
    ('seedGoulash1', 1, 'Beef chuck', 800, 'g', 'in 3 cm cubes'),
    ('seedGoulash1', 2, 'Yellow onions', 2, NULL, 'chopped'),
    ('seedGoulash1', 3, 'Garlic', 2, 'cloves', NULL),
    ('seedGoulash1', 4, 'Paprika powder', 2, 'tbsp', NULL),
    ('seedGoulash1', 5, 'Caraway seeds', 1, 'tsp', NULL),
    ('seedGoulash1', 6, 'Crushed tomatoes', 400, 'g', NULL),
    ('seedGoulash1', 7, 'Beef stock', 5, 'dl', NULL),
    ('seedGoulash1', 8, 'Potatoes', 500, 'g', 'in cubes'),
    ('seedBrownie1', 1, 'Butter', 200, 'g', NULL),
    ('seedBrownie1', 2, 'Dark chocolate', 200, 'g', NULL),
    ('seedBrownie1', 3, 'Eggs', 3, NULL, NULL),
    ('seedBrownie1', 4, 'Sugar', 3, 'dl', NULL),
    ('seedBrownie1', 5, 'Flour', 1, 'dl', NULL),
    ('seedBrownie1', 6, 'Cocoa powder', 3, 'tbsp', NULL),
    ('seedBrownie1', 7, 'Salt', NULL, NULL, 'a pinch'),
    ('seedChilli01', 1, 'Minced beef', 500, 'g', NULL),
    ('seedChilli01', 2, 'Yellow onion', 1, NULL, 'chopped'),
    ('seedChilli01', 3, 'Garlic', 2, 'cloves', NULL),
    ('seedChilli01', 4, 'Red chili', 1, NULL, 'finely chopped'),
    ('seedChilli01', 5, 'Ground cumin', 2, 'tsp', NULL),
    ('seedChilli01', 6, 'Paprika powder', 1, 'tbsp', NULL),
    ('seedChilli01', 7, 'Crushed tomatoes', 800, 'g', NULL),
    ('seedChilli01', 8, 'Tomato paste', 2, 'tbsp', NULL),
    ('seedChilli01', 9, 'Kidney beans', 400, 'g', 'drained')
) AS v(recipe_id, position, name, amount, unit, note)
WHERE NOT EXISTS (SELECT 1 FROM recipe_ingredients i WHERE i.recipe_id = v.recipe_id);
