CREATE TABLE infos (
    id BIGSERIAL PRIMARY KEY,
    author VARCHAR(255),
    description TEXT,
    language VARCHAR(50),
    detailed_info TEXT
);

CREATE TABLE commentaries (
    id BIGSERIAL PRIMARY KEY,
    book_number INTEGER NOT NULL,
    chapter_number_from INTEGER,
    verse_number_from INTEGER,
    chapter_number_to INTEGER,
    verse_number_to INTEGER,
    is_preceding VARCHAR(20),
    marker VARCHAR(20),
    text TEXT,
    info_id BIGINT,
    CONSTRAINT fk_commentaries_info
        FOREIGN KEY (info_id) REFERENCES infos(id)
);

CREATE INDEX idx_commentaries_book_ref
    ON commentaries (book_number, chapter_number_from, verse_number_from);