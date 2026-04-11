-- Seed design templates and assets for /designs recommendations

-- Templates
INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Modern 2BHK Balance', 'Balanced storage and clean visuals for compact homes.', '2BHK', 'MEDIUM', 'STORAGE', 'MODERN', true, false, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Modern 2BHK Balance');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Scandi Kitchen Refresh', 'Bright cabinetry with warm wood accents.', '3BHK', 'PREMIUM', 'AESTHETICS', 'MINIMAL', true, false, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Scandi Kitchen Refresh');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Compact 1BHK Smart', 'Space-saving layout with multi-use furniture.', '1BHK', 'LOW', 'BUDGET', 'MINIMAL', false, false, false, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Compact 1BHK Smart');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Luxury Villa Concept', 'High-end finishes with statement lighting.', 'VILLA', 'PREMIUM', 'AESTHETICS', 'LUXURY', true, true, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Luxury Villa Concept');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Minimal 3BHK Calm', 'Muted palette with soft textures.', '3BHK', 'MEDIUM', 'AESTHETICS', 'MINIMAL', true, false, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Minimal 3BHK Calm');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Budget 2BHK Starter', 'Affordable materials with durable finishes.', '2BHK', 'LOW', 'BUDGET', 'MODERN', false, false, false, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Budget 2BHK Starter');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Storage Focus 3BHK', 'Wall-to-wall storage and modular units.', '3BHK', 'MEDIUM', 'STORAGE', 'MODERN', true, false, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Storage Focus 3BHK');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Aesthetic Loft 2BHK', 'Loft-inspired spaces with warm textures.', '2BHK', 'PREMIUM', 'AESTHETICS', 'LUXURY', true, false, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Aesthetic Loft 2BHK');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Premium Family 3BHK', 'Family-friendly layout with durable finishes.', '3BHK', 'PREMIUM', 'STORAGE', 'MODERN', true, false, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Premium Family 3BHK');

INSERT INTO design_template (name, description, home_type, budget_level, priority, style, has_balcony, has_garden, has_parking, active, created_at)
SELECT 'Villa Courtyard Retreat', 'Indoor-outdoor flow with natural stone.', 'VILLA', 'PREMIUM', 'AESTHETICS', 'LUXURY', true, true, true, true, now()
WHERE NOT EXISTS (SELECT 1 FROM design_template WHERE name = 'Villa Courtyard Retreat');

-- Assets
INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_modern_2bhk', 'https://images.unsplash.com/photo-1484154218962-a197022b5858?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_modern_2bhk');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_scandi_kitchen', 'https://images.unsplash.com/photo-1556909212-d5b604d0c90d?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'KITCHEN', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_scandi_kitchen');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_compact_1bhk', 'https://images.unsplash.com/photo-1502005097973-6a7082348e28?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_compact_1bhk');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_luxury_villa', 'https://images.unsplash.com/photo-1505691938895-1758d7feb511?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'BEDROOM', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_luxury_villa');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_minimal_3bhk', 'https://images.unsplash.com/photo-1493663284031-b7e3aefcae8e?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_minimal_3bhk');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_budget_2bhk', 'https://images.unsplash.com/photo-1449844908441-8829872d2607?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_budget_2bhk');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_storage_3bhk', 'https://images.unsplash.com/photo-1501045661006-fcebe0257c3f?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'BEDROOM', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_storage_3bhk');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_aesthetic_loft', 'https://images.unsplash.com/photo-1519710164239-da123dc03ef4?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_aesthetic_loft');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_premium_family', 'https://images.unsplash.com/photo-1489515217757-5fd1be406fef?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_premium_family');

INSERT INTO design_asset (cloudinary_public_id, asset_url, asset_type, room_type, created_at)
SELECT 'tmpl_villa_courtyard', 'https://images.unsplash.com/photo-1505691723518-36a5ac3be353?q=80&w=1200&auto=format&fit=crop', 'IMAGE', 'HALL', now()
WHERE NOT EXISTS (SELECT 1 FROM design_asset WHERE cloudinary_public_id = 'tmpl_villa_courtyard');

-- Template to asset links
INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_modern_2bhk'
WHERE dt.name = 'Modern 2BHK Balance'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_scandi_kitchen'
WHERE dt.name = 'Scandi Kitchen Refresh'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_compact_1bhk'
WHERE dt.name = 'Compact 1BHK Smart'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_luxury_villa'
WHERE dt.name = 'Luxury Villa Concept'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_minimal_3bhk'
WHERE dt.name = 'Minimal 3BHK Calm'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_budget_2bhk'
WHERE dt.name = 'Budget 2BHK Starter'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_storage_3bhk'
WHERE dt.name = 'Storage Focus 3BHK'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_aesthetic_loft'
WHERE dt.name = 'Aesthetic Loft 2BHK'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_premium_family'
WHERE dt.name = 'Premium Family 3BHK'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );

INSERT INTO design_template_asset (design_template_id, design_asset_id)
SELECT dt.id, da.id
FROM design_template dt
JOIN design_asset da ON da.cloudinary_public_id = 'tmpl_villa_courtyard'
WHERE dt.name = 'Villa Courtyard Retreat'
  AND NOT EXISTS (
    SELECT 1 FROM design_template_asset dta
    WHERE dta.design_template_id = dt.id AND dta.design_asset_id = da.id
  );
