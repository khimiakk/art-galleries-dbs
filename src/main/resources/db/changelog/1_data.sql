DROP DATABASE art_galleries;
CREATE DATABASE art_galleries;

INSERT INTO Curator (curatorID, curatorName) VALUES
                                                 (1, 'Anna Melnyk'),
                                                 (2, 'John Carter'),
                                                 (3, 'Olena Kovalenko');

INSERT INTO Artist (artistID, artistFirstName, artistLastName, artistEmail, biographyNote) VALUES
                                                                                               (1, 'Pablo', 'Picasso', 'picasso@email.com', 'Famous Spanish painter and sculptor'),
                                                                                               (2, 'Claude', 'Monet', 'monet@email.com', 'Founder of Impressionism and master of light'),
                                                                                               (3, 'Frida', 'Kahlo', 'frida@email.com', 'Mexican surrealist artist known for self-portraits'),
                                                                                               (4, 'Vincent', 'van Gogh', 'vangogh@email.com', 'Dutch post-impressionist painter'),
                                                                                               (5, 'Georgia', 'O''Keeffe', 'okeeffe@email.com', 'American modernist painter inspired by landscapes');

INSERT INTO Exhibition (exhibitionID, exhibitionTitle, startDate, endDate, durationDays, curatorID, exhibitionTheme, totalAssignedArtworks) VALUES
                                                                                                                                                (1, 'Modern Visions', '2026-03-01', '2026-03-31', 30, 1, 'Modern and Avant-Garde', 2),
                                                                                                                                                (2, 'Impressionist Light', '2026-04-01', '2026-04-20', 19, 2, 'Impressionism', 2),
                                                                                                                                                (3, 'Inner Worlds', '2026-05-05', '2026-05-25', 20, 3, 'Identity and Emotion', 2),
                                                                                                                                                (4, 'Nature in Color', '2026-06-10', '2026-06-30', 20, 1, 'Nature and Landscape', 1);

INSERT INTO ArtistStyle (artistID, styleName) VALUES
                                                  (1, 'Cubism'),
                                                  (1, 'Surrealism'),
                                                  (2, 'Impressionism'),
                                                  (3, 'Surrealism'),
                                                  (3, 'Symbolism'),
                                                  (4, 'Expressionism'),
                                                  (4, 'Post-Impressionism'),
                                                  (5, 'Abstract Art'),
                                                  (5, 'Modernism');