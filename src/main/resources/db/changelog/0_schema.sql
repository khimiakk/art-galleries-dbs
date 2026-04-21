CREATE TABLE Curator (
                         curatorID INT NOT NULL PRIMARY KEY,
                         curatorName VARCHAR(100) NOT NULL
);

CREATE TABLE Artist (
                        artistID INT NOT NULL PRIMARY KEY,
                        artistFirstName VARCHAR(100) NOT NULL,
                        artistLastName VARCHAR(100) NOT NULL,
                        artistEmail VARCHAR(150),
                        biographyNote VARCHAR(500)
);

CREATE TABLE Exhibition (
                            exhibitionID INT NOT NULL PRIMARY KEY,
                            exhibitionTitle VARCHAR(200) NOT NULL,
                            startDate DATE NOT NULL,
                            endDate DATE NOT NULL,
                            durationDays INT NOT NULL,
                            curatorID INT NOT NULL,
                            exhibitionTheme VARCHAR(200),
                            totalAssignedArtworks INT,
                            CONSTRAINT fk_exhibition_curator
                                FOREIGN KEY (curatorID) REFERENCES Curator(curatorID)
                                    ON UPDATE CASCADE
                                    ON DELETE RESTRICT
);

CREATE TABLE ArtistStyle (
                             artistID INT NOT NULL,
                             styleName VARCHAR(100) NOT NULL,
                             PRIMARY KEY (artistID, styleName),
                             CONSTRAINT fk_artiststyle_artist
                                 FOREIGN KEY (artistID) REFERENCES Artist(artistID)
                                     ON UPDATE CASCADE
                                     ON DELETE CASCADE
);