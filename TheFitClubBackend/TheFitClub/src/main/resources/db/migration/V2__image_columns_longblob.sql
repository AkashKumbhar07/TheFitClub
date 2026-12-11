-- Hibernate maps byte[] to varbinary(255), which rejects real images.
ALTER TABLE certificates MODIFY certificate_img LONGBLOB NULL;
ALTER TABLE users MODIFY profile_pic LONGBLOB NULL;
ALTER TABLE trainer MODIFY profile_pic LONGBLOB NULL;
