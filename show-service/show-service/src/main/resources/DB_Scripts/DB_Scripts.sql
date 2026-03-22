CREATE TABLE cities (
    id          BIGSERIAL    PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    state       VARCHAR(100) NOT NULL,
    country     VARCHAR(50)  NOT NULL DEFAULT 'India',
    is_active   BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);


-----------------------------------------------------
CREATE TABLE theatres (
    id          BIGSERIAL    PRIMARY KEY,
    name        VARCHAR(200) NOT NULL,
    partner_id  BIGINT       NOT NULL,
    city_id     BIGINT       NOT NULL REFERENCES cities(id),
    address     TEXT         NOT NULL,
    pincode     VARCHAR(10),
    latitude    DOUBLE PRECISION,
    longitude   DOUBLE PRECISION,
    phone       VARCHAR(20),
    amenities   TEXT,
    status      VARCHAR(30)  NOT NULL DEFAULT 'ACTIVE',
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_theatres_city_id  ON theatres(city_id);
CREATE INDEX idx_theatres_partner  ON theatres(partner_id);
CREATE INDEX idx_theatres_status   ON theatres(status);
---------------------------------
CREATE TABLE screens (
    id                BIGSERIAL    PRIMARY KEY,
    theatre_id        BIGINT       NOT NULL REFERENCES theatres(id),
    name              VARCHAR(100) NOT NULL,
    total_capacity    INTEGER      NOT NULL,
    supported_formats VARCHAR(100),
    seat_layout       JSONB,
    status            VARCHAR(30)  NOT NULL DEFAULT 'ACTIVE',
    created_at        TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at        TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_screens_theatre_id ON screens(theatre_id);
CREATE INDEX idx_screens_status     ON screens(status);

CREATE TABLE shows (
    id          BIGSERIAL    PRIMARY KEY,
    movie_id    VARCHAR(100) NOT NULL,
    theatre_id  BIGINT       NOT NULL REFERENCES theatres(id),
    screen_id   BIGINT       NOT NULL REFERENCES screens(id),
    city_id     BIGINT       NOT NULL REFERENCES cities(id),
    show_date   DATE         NOT NULL,
    show_time   TIME         NOT NULL,
    language    VARCHAR(20)  NOT NULL,
    format      VARCHAR(10),
    base_price  NUMERIC(10,2) NOT NULL,
    status      VARCHAR(30)  NOT NULL DEFAULT 'SCHEDULED',
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP    NOT NULL DEFAULT NOW(),
    UNIQUE (screen_id, show_date, show_time)
);

CREATE INDEX idx_shows_movie_id   ON shows(movie_id);
CREATE INDEX idx_shows_theatre_id ON shows(theatre_id);
CREATE INDEX idx_shows_screen_id  ON shows(screen_id);
CREATE INDEX idx_shows_city_id    ON shows(city_id);
CREATE INDEX idx_shows_date       ON shows(show_date);
CREATE INDEX idx_shows_status     ON shows(status);


CREATE TABLE seat_inventory (
    id       BIGSERIAL     PRIMARY KEY,
    show_id  BIGINT        NOT NULL REFERENCES shows(id),
    seat_id  VARCHAR(10)   NOT NULL,
    category VARCHAR(20)   NOT NULL,
    price    NUMERIC(10,2) NOT NULL,
    status   VARCHAR(20)   NOT NULL DEFAULT 'AVAILABLE',
    version  BIGINT        NOT NULL DEFAULT 0,
    created_at TIMESTAMP   NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP   NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_show_seat UNIQUE (show_id, seat_id)
);

CREATE INDEX idx_seat_inv_show_id  ON seat_inventory(show_id);
CREATE INDEX idx_seat_inv_status   ON seat_inventory(status);
CREATE INDEX idx_seat_inv_category ON seat_inventory(category);

-- ─────────────────────────────────────────────────────────────────
-- OFFERS table
-- ─────────────────────────────────────────────────────────────────
CREATE TABLE offers (
    id              BIGSERIAL       PRIMARY KEY,
    title           VARCHAR(200)    NOT NULL,
    description     VARCHAR(500),
    offer_type      VARCHAR(50)     NOT NULL,
    -- CITY_WIDE | THEATRE_SPECIFIC | CITY_THEATRE | PLATFORM_WIDE

    discount_type   VARCHAR(20)     NOT NULL,
    -- PERCENTAGE | FLAT

    discount_value  NUMERIC(10,2)   NOT NULL,
    max_discount    NUMERIC(10,2),
    -- cap on PERCENTAGE discounts
    -- e.g. 20% off but max ₹100 discount

    min_booking_amount NUMERIC(10,2),
    -- minimum order value to apply offer

    city_id         BIGINT          REFERENCES cities(id),
    -- NULL = applies to all cities
    -- NOT NULL = only for that city

    theatre_id      BIGINT          REFERENCES theatres(id),
    -- NULL = applies to all theatres in city
    -- NOT NULL = only for that specific theatre

    applicable_on   VARCHAR(20)     NOT NULL DEFAULT 'ALL',
    -- ALL | WEEKEND | WEEKDAY | MORNING | AFTERNOON | EVENING | NIGHT

    criteria        JSONB,
    -- additional flexible rules (payment method, user type etc.)

    stackable       BOOLEAN         NOT NULL DEFAULT FALSE,
    -- can this be combined with other offers?

    max_uses        INTEGER,
    -- NULL = unlimited uses

    used_count      INTEGER         NOT NULL DEFAULT 0,
    -- track how many times offer has been used

    valid_from      TIMESTAMP       NOT NULL,
    valid_to        TIMESTAMP       NOT NULL,
    status          VARCHAR(20)     NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW(),

    -- business rule: theatre_id must belong to city_id
    CONSTRAINT chk_theatre_city CHECK (
        theatre_id IS NULL OR city_id IS NOT NULL
    )
);

CREATE INDEX idx_offers_city_id     ON offers(city_id);
CREATE INDEX idx_offers_theatre_id  ON offers(theatre_id);
CREATE INDEX idx_offers_status      ON offers(status);
CREATE INDEX idx_offers_valid       ON offers(valid_from, valid_to);
CREATE INDEX idx_offers_type        ON offers(offer_type);