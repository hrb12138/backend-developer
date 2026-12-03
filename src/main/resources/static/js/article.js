const deleteBtn=document.querySelector('#deleteBtn');
const updateBtn=document.querySelector('#updateBtn');

if(deleteBtn){
    deleteBtn.addEventListener('click',(e)=>{
        //http://localhost:8080/api/articles/
        const confirm_result=confirm('Are you sure?');
        if(confirm_result==false){
            return;
        }
        const blogId=document.querySelector('#articleId').value;
        // alert('blogId:'+blogId);
        fetch(`/api/articles/${blogId}`,{method:'DELETE'})
            .then(()=>{
                alert('삭제가 완료되었습니다')
                location.replace('/articles');
            });
    })
    updateBtn.addEventListener('click',(e)=>{
        const blogId=document.querySelector('#articleId').value;
        // alert('blogId:'+blogId);
    })
}
