using my.bookshop from '../db/notes';

@path: 'notes'
service NotesService @(requires: 'authenticated-user') {
    entity Notes as projection on bookshop.Notes;
}
