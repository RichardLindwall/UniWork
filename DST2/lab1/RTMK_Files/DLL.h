#ifndef DLL_h
#define DLL_h

void insertLast(struct _list *lst, struct l_obj *obj);
void insertLastmBox(struct _mailbox *mBox, struct msgobj *msg);
void deleteFirstmBox(struct _mailbox *mBox);
void insertInOrder(struct _list *lst, struct l_obj *obj);
struct l_obj *extract(struct _list *lst);
struct l_obj *extractNode(struct _list *lst, struct l_obj *obj);

#endif